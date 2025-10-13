package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public class CarpoolDiscount implements RateModifier {

    private static final BigDecimal MULTIPLIER = new BigDecimal("0.9");

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(MULTIPLIER);
    }
    
}
