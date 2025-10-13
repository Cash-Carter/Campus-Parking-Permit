package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public class MotorcycleVehicleModifier implements RateModifier {

    private static final BigDecimal MULTIPLIER = new BigDecimal("0.70");

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(MULTIPLIER);
    }

}
