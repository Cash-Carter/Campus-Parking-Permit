package model.modifiers;

import java.math.BigDecimal;

public class MonthsModifier implements RateModifier {

    private int months;

    public MonthsModifier(int months) {
        this.months = months;
    }

    @Override
    public BigDecimal applyTo(BigDecimal in) {
        return in.multiply(new BigDecimal(months));
    }
    
}
