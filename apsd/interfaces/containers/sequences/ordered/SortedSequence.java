package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.SortedIterableContainer;

/** Interface: OrderedSequence & SortedIterableContainer. */
public interface SortedSequence<T extends SortedSequence<T, Data>, Data extends Comparable<? super Data>>
        extends OrderedSequence<T, Data>, SortedIterableContainer<T, Data> {
    // Must extend OrderedSequence and SortedIterableContainer.
    // T must have a recursive bound.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Override specific member functions from MembershipContainer */
    /* ************************************************************************ */

    // Exists
    @Override
    default boolean Exists(Data dat) {
        if (Search(dat) != null) {
            return true;
        } else
            return false;
    }

    /* ************************************************************************ */
    /* Override specific member functions from OrderedContainer */
    /* ************************************************************************ */

    // Min
    @Override
    default Data Min() {
        if (IsEmpty()) {
            return null;
        } else
            return GetFirst();
    }

    // Max
    @Override
    default Data Max() {
        if (IsEmpty()) {
            return null;
        } else
            return GetFirst();
    }

    // Predecessor
    @Override
    default Data Predecessor(Data dat) {
        Natural pos = SearchPredecessor(dat);

        if (pos != null) {
            return GetAt(pos);
        } else
            return null;
    }

    // Successor
    @Override
    default Data Successor(Data dat) {
        Natural pos = SearchSuccessor(dat);

        if (pos != null) {
            return GetAt(pos);
        } else
            return null;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // Search
    @Override
    default Natural Search(Data dat) {
        if (dat == null) {
            return null;
        }
        long left = 0L;
        long right = Size().ToLong();
        while (left < right) {
            long mid = (left + ((right - left) / 2L));
            Data cur = GetAt(Natural.Of(mid));
            int cmp = cur.compareTo(dat);
            if (cmp > 0) {
                right = mid;
            } else if (cmp < 0) {
                left = mid + 1L;
            } else {
                return Natural.Of(mid);
            }
        }
        return null;
    }

    /* ************************************************************************ */
    /* Override specific member functions from OrderedSequence */
    /* ************************************************************************ */

    // SearchPredecessor
    @Override
    default Natural SearchPredecessor(Data dat) {
        if (dat == null) {
            return null;
        }
        long left = 0L;
        long right = Size().ToLong();
        Long pred = null;
        while (left < right) {
            long mid = left + (right - left) / 2L;
            Data cur = GetAt(Natural.Of(mid));
            if (cur.compareTo(dat) < 0) {
                pred = mid;
                left = mid + 1L;
            } else {
                right = mid;
            }
        }
        if (pred == null) {
            return null;
        } else
            return Natural.Of(pred);

    }

    // SearchSuccessor
    @Override
    default Natural SearchSuccessor(Data dat) {
        if (dat == null) {
            return null;
        }
        long left = 0L;
        long right = Size().ToLong();
        Long succ = null;
        while (left < right) {
            long mid = left + (right - left) / 2L;
            Data cur = GetAt(Natural.Of(mid));
            if (cur.compareTo(dat) > 0) {
                succ = mid;
                right = mid;
            } else {
                left = mid + 1L;
            }
        }
        if (succ == null) {
            return null;
        } else
            return Natural.Of(succ);
    }

}
