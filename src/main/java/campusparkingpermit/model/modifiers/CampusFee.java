package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public class CampusFee implements RateModifier {

    private static final BigDecimal MULTIPLIER = new BigDecimal("1.05");

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(MULTIPLIER);
    }
    
}
