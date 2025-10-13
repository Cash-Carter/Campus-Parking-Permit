package campusparkingpermit.model;

import java.math.BigDecimal;
import java.util.Iterator;

public class RateModifierTrace implements Iterable<RateModifierTrace> {
    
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
    
    @Override
    public Iterator<RateModifierTrace> iterator() {
        return new RateModifierTraceIterator(this);
    }

    private class RateModifierTraceIterator implements Iterator<RateModifierTrace> {

        private RateModifierTrace current;

        public RateModifierTraceIterator(RateModifierTrace rateModifierTrace) {
            current = rateModifierTrace;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public RateModifierTrace next() {
            RateModifierTrace result = current;
            current = current.next;
            return result;
        }
    }

}
