package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/**
 * Interface: Iteratore in avanti.
 */
public interface ForwardIterator<Data> extends Iterator<Data> {
    // Must extend Iterator.

    /* ************************************************************************ */
    /* Specific member functions of ForwardIterator                             */
    /* ************************************************************************ */

    // Next
    default void Next() {
        DataNNext();
    }

    default void Next(long stp) {
        while (stp > 0) {
            --stp;
            Next();
        }
    }

    default void Next(Natural stp) {
        if (stp == null) {
            throw new NullPointerException("Il Natural non puó essere null");
        }
        Next(stp.ToLong());
    }


    // DataNNext
    abstract Data DataNNext();

    // ForEachForward
    default boolean ForEachForward(Predicate<Data> pred) {
        if (pred != null) {
            while (this.IsValid()) {
                if (pred.Apply(DataNNext())) {
                    return true;
                }
            }
        }
        return false;
    }

}
