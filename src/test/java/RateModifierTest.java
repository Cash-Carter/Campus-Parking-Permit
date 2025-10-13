import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;

import org.junit.Test;

import campusparkingpermit.model.modifiers.MotorcycleVehicleModifier;
import campusparkingpermit.model.modifiers.RateModifier;
import campusparkingpermit.model.modifiers.SuvVehicleModifier;

public class RateModifierTest {
    
    @Test
    public void vehicleType() {
        RateModifier[] rateModifiers = {new MotorcycleVehicleModifier(), new SuvVehicleModifier()};
        
        assertEquals(rateModifiers[0].applyTo(new BigDecimal(1)), new BigDecimal(1).multiply(new BigDecimal("0.70")));
        assertEquals(rateModifiers[1].applyTo(new BigDecimal(1)), new BigDecimal(1).multiply(new BigDecimal("1.15")));
    }

}
