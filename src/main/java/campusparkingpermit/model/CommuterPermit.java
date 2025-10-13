package campusparkingpermit.model;

import java.math.BigDecimal;

import campusparkingpermit.model.modifiers.CommuterPermitDiscount;

public final class CommuterPermit extends Permit {

    private static final BigDecimal COMMUTER_PERMIT_PRICE = new BigDecimal("35");

    public CommuterPermit() {
        super(COMMUTER_PERMIT_PRICE);
        addRateModifier(new CommuterPermitDiscount());
    }

}
