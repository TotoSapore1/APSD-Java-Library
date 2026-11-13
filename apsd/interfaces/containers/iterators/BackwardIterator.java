package apsd.interfaces.containers.iterators;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.traits.Predicate;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/**
 * Interface: Iteratore all'indietro.
 */
public interface BackwardIterator<Data> extends Iterator<Data> {
    // Must extend Iterator.

    /* ************************************************************************ */
    /* Specific member functions of BackwardIterator                            */
    /* ************************************************************************ */

    // Prev
    default void Prev() {
        DataNPrev();
    }

    default void Prev(long stp) {
        while (stp > 0) {
            --stp;
            Prev();
        }
    }

    default void Prev(Natural stp) {
        if (stp == null) {
            throw new NullPointerException("Il Natural non puó essere null");
        }
        Prev(stp.ToLong());
    }

    // DataNPrev
    abstract Data DataNPrev();

    // ForEachBackward
    default boolean ForEachBackward(Predicate<Data> pred) {
        if (pred != null) {
            while (this.IsValid()) {
                if (pred.Apply(DataNPrev())) {
                    return true;
                }
            }
        }
        return false;
    }

}
