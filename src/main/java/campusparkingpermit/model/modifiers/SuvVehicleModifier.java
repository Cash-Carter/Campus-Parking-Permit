package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public class SuvVehicleModifier implements RateModifier {

    private static final BigDecimal MULTIPLIER = new BigDecimal("1.15");

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(MULTIPLIER);
    }

}
