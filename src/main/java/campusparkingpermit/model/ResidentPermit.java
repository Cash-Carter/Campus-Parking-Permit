package campusparkingpermit.model;

import java.math.BigDecimal;

public final class ResidentPermit extends Permit {

    private static final BigDecimal RESIDENT_PERMIT_PRICE = new BigDecimal("45");

    public ResidentPermit() {
        super(RESIDENT_PERMIT_PRICE);
    }
    
}
