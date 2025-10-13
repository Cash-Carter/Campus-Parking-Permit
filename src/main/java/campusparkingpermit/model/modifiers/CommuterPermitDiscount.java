package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public class CommuterPermitDiscount implements RateModifier {

    private static final BigDecimal MULTIPLIER = new BigDecimal("0.85");

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(MULTIPLIER);
    }
    
}
