package apsd.interfaces.containers.base.ordered;

import apsd.interfaces.containers.base.TraversableContainer;

/** Interface: OrderedContainer & TraversableContainer. */
public interface OrderedTraversableContainer<T extends OrderedTraversableContainer<T, Data>, Data extends Comparable<? super Data>>
        extends OrderedContainer<T, Data>, TraversableContainer<T, Data> {
    // Must extend OrderedContainer and TraversableContainer.
    // T must have a recursive bound.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Specific member functions of OrderedTraversableContainer */
    /* ************************************************************************ */

    // Min
    @Override // TODO Override?
    default Data Min() {
        return FoldForward((dat, min) -> {
            if (dat == null) {
                return min;
            }
            if (min == null || dat.compareTo(min) < 0) {
                return dat;
            }
            return min;
        }, null);
    }

    // Max
    @Override
    default Data Max() {
        return FoldForward((dat, max) -> {
            if (dat == null) {
                return max;
            }
            if (max == null || dat.compareTo(max) > 0) {
                return dat;
            }
            return max;
        }, null);
    }

    // Predecessor
    @Override
    default Data Predecessor(Data dat) {
        if (dat == null) {
            return null;
        }
        return FoldForward((cur, pred) -> {
            if (cur != null && cur.compareTo(dat) < 0) {
                if (pred == null || cur.compareTo(pred) > 0) {
                    return cur;
                }
            }
            return pred;
        }, null);
    }

    // Successor
    @Override
    default Data Successor(Data dat) {
        if (dat == null) {
            return null;
        }
        return FoldForward((cur, succ) -> {
            if (cur != null && cur.compareTo(dat) > 0) {
                if (succ == null || cur.compareTo(succ) < 0) {
                    return cur;
                }
            }
            return succ;
        }, null);
    }

}
