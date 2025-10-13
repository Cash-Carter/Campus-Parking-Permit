package campusparkingpermit;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Scanner;

import campusparkingpermit.model.CommuterPermit;
import campusparkingpermit.model.Permit;
import campusparkingpermit.model.RateModifierTrace;
import campusparkingpermit.model.ResidentPermit;
import campusparkingpermit.model.modifiers.CampusFee;
import campusparkingpermit.model.modifiers.CarpoolDiscount;
import campusparkingpermit.model.modifiers.CommuterPermitDiscount;
import campusparkingpermit.model.modifiers.MonthsModifier;
import campusparkingpermit.model.modifiers.MotorcycleVehicleModifier;
import campusparkingpermit.model.modifiers.SuvVehicleModifier;

public class Main {

    private static final String PERMIT_TYPE_OPTIONS = "[(commuter | c) | (resident | r)]";
    private static final String PERMIT_TYPE_REGEX = "commuter|c|resident|r/ix";
    private static final String PERMIT_TYPE_QUESTION = "Permit type %s: ".formatted(PERMIT_TYPE_OPTIONS);
    private static final String PERMIT_TYPE_INVALID = "\"%s\" does not match one of %s, please try again.\n".formatted("%s", PERMIT_TYPE_OPTIONS);

    private static final String VEHICLE_TYPE_OPTIONS = "[(car | c) | (suv | s) | (motorcycle | m)]";
    private static final String VEHICLE_TYPE_REGEX = "car|c|suv|s|motorcycle|m/ix";
    private static final String VEHICLE_TYPE_QUESTION = "Vehicle type %s: ".formatted(VEHICLE_TYPE_OPTIONS);
    private static final String VEHICLE_TYPE_INVALID = "\"%s\" does not match one of %s, please try again.\n".formatted("%s", VEHICLE_TYPE_OPTIONS);

    private static final String CARPOOL_OPTIONS = "[(yes | y) | (no | n)]";
    private static final String CARPOOL_REGEX = "yes|y|no|n/ix";
    private static final String CARPOOL_QUESTION = "Apply carpool discount %s: ".formatted(CARPOOL_OPTIONS);
    private static final String CARPOOL_INVALID = "\"%s\" does not match one of %s, please try again.\n".formatted("%s", CARPOOL_OPTIONS);

    private static final String MONTHS_OPTIONS = "[1-12]";
    private static final String MONTHS_QUESTION = "Number of months %s: ".formatted(MONTHS_OPTIONS);
    private static final String MONTHS_INVALID = "\"%s\" in not in the range %s, please try again.\n".formatted("%s", MONTHS_OPTIONS);

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        Permit permit;
        switch (askUntilMatch(PERMIT_TYPE_QUESTION, PERMIT_TYPE_INVALID, PERMIT_TYPE_REGEX)) {
            case "commuter":
            case "c":
                permit = new CommuterPermit();
                break;
            case "resident":
            case "r":
                permit = new ResidentPermit();
                break;
            default:
                throw new Exception("Improper regex, this should be unreachable.");
        }

        switch (askUntilMatch(VEHICLE_TYPE_QUESTION, VEHICLE_TYPE_INVALID, VEHICLE_TYPE_REGEX)) {
            case "suv":
            case "s":
                permit.addRateModifier(new SuvVehicleModifier());
                break;
            case "motorcycle":
            case "m":
                permit.addRateModifier(new MotorcycleVehicleModifier());
        }

        switch (askUntilMatch(CARPOOL_QUESTION, CARPOOL_INVALID, CARPOOL_REGEX)) {
            case "yes":
            case "y":
                permit.addRateModifier(new CarpoolDiscount());
                break;
        }

        while (true) {
            System.out.print(MONTHS_QUESTION);
            String in = scanner.next();
            try {
                permit.addRateModifier(new MonthsModifier(Integer.parseInt(in)));
                break;
            } catch (Exception e) {
                System.out.printf(MONTHS_INVALID, in);
            }
        }

        permit.addRateModifier(new CampusFee());

        permit.validate();

        System.out.print(formatRecipt(permit.getPrice()));
    }

    private static String askUntilMatch(String question, String invalidMessage, String regex) {
        String in;
        System.out.print(question);
        while (!(in = scanner.next()).matches(regex))
            System.out.printf(invalidMessage + question, in);
        return in.toLowerCase().trim();
    }

    private static String formatRecipt(RateModifierTrace rateModifierTrace) {
        String result = "";

        for (RateModifierTrace current : rateModifierTrace) {
            Object effector = current.getEffector();
            String price = formatCurrency(current.getPrice());
            
            if (effector instanceof ResidentPermit) {
                result += "Permit type: resident - %s\n".formatted(price);
            } else if (effector instanceof CommuterPermit) {
                result += "Permit type: commuter - %s\n".formatted(price);
            } else if (effector instanceof CommuterPermitDiscount) {
                result += "Commuter automatic discount -15%% - %s\n".formatted(price);
            } else if (effector instanceof SuvVehicleModifier) {
                result += "SUV +15%% - %s\n".formatted(price);
            } else if (effector instanceof MotorcycleVehicleModifier) {
                result += "Motorcycle -30%% - %s\n".formatted(price);
            } else if (effector instanceof CarpoolDiscount) {
                result += "Carpool -10%% - %s\n".formatted(price);
            } else if (effector instanceof MonthsModifier) {
                result += "Months (%d) - %s\n".formatted(((MonthsModifier) effector).getMonths(), price);
            } else if (effector instanceof CampusFee) {
                result += "Campus fee +5%% - %s\n".formatted(price);
            }
        }

        return result;
    }

    private static String formatCurrency(BigDecimal bigDecimal) {
        return NumberFormat.getCurrencyInstance().format(bigDecimal);
    }
    
}
