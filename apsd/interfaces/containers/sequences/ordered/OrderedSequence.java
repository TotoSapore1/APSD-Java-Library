package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.OrderedIterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.sequences.Sequence;

/** Interface: Sequence & OrderedIterableContainer. */
public interface OrderedSequence<T extends OrderedSequence<T, Data>, Data extends Comparable<? super Data>>
        extends Sequence<T, Data>, OrderedIterableContainer<T, Data> {
    // Must extend Sequence and OrderedIterableContainer.
    // T must have a recursive bound.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Specific member functions of OrderedSequence */
    /* ************************************************************************ */

    // SearchPredecessor
    default Natural SearchPredecessor(Data dat) {
        if (dat == null) {
            return null;
        }
        ForwardIterator<Data> itr = FIterator();
        long idx = 0L;
        Long predIdx = null;
        Data predVal = null;
        while (itr.IsValid()) {
            Data cur = itr.DataNNext();
            if (cur != null && cur.compareTo(dat) < 0) {
                if (predVal == null || cur.compareTo(predVal) > 0) {
                    predVal = cur;
                    predIdx = idx;
                }
            }
            idx++;
        }
        if (predIdx == null) {
            return null;
        } else
            return Natural.Of(predIdx);
    }

    // SearchSuccessor
    default Natural SearchSuccessor(Data dat) {
        if (dat == null) {
            return null;
        }
        ForwardIterator<Data> itr = FIterator();
        long idx = 0L;
        Long succIdx = null;
        Data succVal = null;
        while (itr.IsValid()) {
            Data cur = itr.DataNNext();
            if (cur != null && cur.compareTo(dat) > 0) {
                if (succVal == null || cur.compareTo(succVal) < 0) {
                    succVal = cur;
                    succIdx = idx;
                }
            }
            idx++;
        }
        if (succIdx == null) {
            return null;
        } else
            return Natural.Of(succIdx);
    }

}
