package campusparkingpermit.model.modifiers;

import java.math.BigDecimal;

public interface RateModifier {
    public BigDecimal applyTo(BigDecimal in);
}
