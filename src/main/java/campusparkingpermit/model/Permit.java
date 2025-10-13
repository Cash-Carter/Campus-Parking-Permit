package campusparkingpermit.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import campusparkingpermit.model.modifiers.*;

public abstract class Permit implements Validatable {

    private static final List<Class<? extends RateModifier>> rateModifierOrder = new ArrayList<Class<? extends RateModifier>>();
    
    private BigDecimal price;
    private List<RateModifier> rateModifiers = new ArrayList<RateModifier>();

    public RateModifierTrace getPrice() {
        return new RateModifierTrace(
                price,
                this,
                applyRateModifiers(price, 0)
        );
    }

    private RateModifierTrace applyRateModifiers(BigDecimal currentPrice, int rateModifierIndex) {
        if (rateModifierIndex >= rateModifiers.size())
            return null;
        
        RateModifier rateModifier = rateModifiers.get(rateModifierIndex);
        BigDecimal newPrice = rateModifier.applyTo(currentPrice);
        
        return new RateModifierTrace(
                newPrice,
                rateModifier,
                applyRateModifiers(newPrice, rateModifierIndex + 1)
        );
    }

    public Permit(BigDecimal price) {
        this.price = price;

        rateModifierOrder.add(CommuterPermitDiscount.class);
        rateModifierOrder.add(SuvVehicleModifier.class);
        rateModifierOrder.add(MotorcycleVehicleModifier.class);
        rateModifierOrder.add(CarpoolDiscount.class);
        rateModifierOrder.add(CampusFee.class);
    }

    public void addRateModifier(RateModifier rateModifier) {
        rateModifiers.add(rateModifier);
    }

    public void validate() throws Exception {
        int lastMatchIndex = 0;

        for (Class<? extends RateModifier> rateModifier : rateModifierOrder)
            for (int currentIndex = 0; currentIndex < rateModifiers.size(); currentIndex++)
                if (rateModifiers.get(currentIndex).getClass() == rateModifier)
                    if (currentIndex < lastMatchIndex)
                        throw new Exception("Modifiers out of order.");
                    else
                        lastMatchIndex = currentIndex;

        if (rateModifiers.get(rateModifiers.size() - 1).getClass() != CampusFee.class)
            throw new Exception("Missing campus fee.");
    }

}
