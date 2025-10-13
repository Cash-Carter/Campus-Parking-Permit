import static org.junit.Assert.*;

import java.math.BigDecimal;

import org.junit.Test;

import campusparkingpermit.model.CommuterPermit;
import campusparkingpermit.model.ResidentPermit;
import campusparkingpermit.model.modifiers.CampusFee;
import campusparkingpermit.model.modifiers.CarpoolDiscount;
import campusparkingpermit.model.modifiers.SuvVehicleModifier;

public class PermitTest {
    
    @Test
    public void wrongOrderTest() {
        ResidentPermit residentPermit = new ResidentPermit();

        residentPermit.addRateModifier(new CarpoolDiscount());
        residentPermit.addRateModifier(new SuvVehicleModifier());
        residentPermit.addRateModifier(new CampusFee());

        assertThrows(Exception.class, () -> {residentPermit.validate();});
    }

    @Test
    public void correctOrderTest() throws Exception {
        CommuterPermit commuterPermit = new CommuterPermit();

        commuterPermit.addRateModifier(new SuvVehicleModifier());
        commuterPermit.addRateModifier(new CarpoolDiscount());
        commuterPermit.addRateModifier(new CampusFee());

        commuterPermit.validate();
    }
}
