package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public class MonthsModifier implements RateModifier {

    private int months;

    public int getMonths() {return months;}

    public MonthsModifier(int months) throws Exception {
        if (months < 1 || months > 12)
            throw new Exception("Months must be between 1 and 12 inclusive.");
        this.months = months;
    }

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(new BigDecimal(months));
    }
    
}
