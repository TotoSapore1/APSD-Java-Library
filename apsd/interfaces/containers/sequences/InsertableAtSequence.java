package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.InsertableContainer;

/**
 * Interface: Sequence con supporto all'inserimento di un dato tramite posizione.
 */
public interface InsertableAtSequence<T extends InsertableAtSequence<T, Data>, Data> extends Sequence<T, Data>, InsertableContainer<T, Data> {
    // Must extend Sequence and InsertableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of InsertableAtSequence                        */
    /* ************************************************************************ */

    // InsertAt
    abstract void InsertAt(Data dat, Natural pos);

    // InsertFirst
    default void InsertFirst(Data dat) {
        InsertAt(dat, Natural.ZERO);
    }

    // InsertLast
    default void InsertLast(Data dat) {
        if (!IsEmpty()) {
            InsertAt(dat, Size().Decrement());
        } else InsertAt(dat, Natural.ZERO);
    }

    /* ************************************************************************ */
    /* Override specific member functions from InsertableContainer              */
    /* ************************************************************************ */

    // Insert
    @Override
    default boolean Insert(Data dat) {
        InsertLast(dat);
        return true;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // SubSequence
    @Override
    default T SubSequence(Natural from, Natural to) {
        if (from == null || to == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }

        T seq = Empty();

        if (from.compareTo(to) <= 0 && to.compareTo(Size()) < 0) { //TODO Creare un oggetto from ogni volta é pesante?
            Natural wrt = Natural.ZERO;
            while (from.compareTo(to) <= 0) {
                seq.InsertAt(GetAt(from), wrt);
                from = from.Increment();
                wrt = wrt.Increment();
            }
        }
        return seq;
    }
}
