package model;

import java.math.BigDecimal;

public class RateModifierTrace {
    
    private BigDecimal price;
    private Object effector;
    private RateModifierTrace next = null;

    public BigDecimal getPrice() {return price;}
    public Object getEffector() {return effector;}
    public RateModifierTrace getNext() {return next;}
    
    public RateModifierTrace(BigDecimal price, Object effector, RateModifierTrace next) {
        this.price = price;
        this.effector = effector;
        this.next = next;
    }

}
