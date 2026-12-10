package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ResizableContainer;

public interface DynVector<T extends DynVector<T, Data>, Data>
        extends ResizableContainer<T>, InsertableAtSequence<T, Data>, RemovableAtSequence<T, Data>, Vector<T, Data> {
    // Must extend ResizableContainer, InsertableAtSequence, RemovableAtSequence,
    // and Vector.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Override specific member functions from InsertableAtSequence */
    /* ************************************************************************ */

    // InsertAt
    @Override
    default void InsertAt(Data dat, Natural pos) {
        if (pos == null) {
            throw new IndexOutOfBoundsException("Il naturale non puó essere null");
        }
        if (pos.compareTo(Size()) > 0) {
            throw new IndexOutOfBoundsException("Indice fuori dai limiti");
        }

        Expand();
        ShiftRight(pos);
        SetAt(dat, pos);
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableAtSequence */
    /* ************************************************************************ */

    // AtNRemove
    @Override
    default Data AtNRemove(Natural pos) {
        ExcIfOutOfBound(pos);

        Data dat = GetAt(pos);
        ShiftLeft(pos.Increment());
        Reduce();
        return dat;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Size
    @Override
    abstract Natural Size();

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // SubSequence
    @Override
    default T SubSequence(Natural from, Natural to) {
        if (from == null || to == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }

        T seq = Empty();

        if (from.compareTo(to) <= 0 && to.compareTo(Size()) < 0) {
            seq.Expand(Natural.Of(to.ToLong() - from.ToLong() + 1));
            Natural wrt = Natural.ZERO;
            while (from.compareTo(to) <= 0) {
                seq.SetAt(GetAt(from), wrt);
                from = from.Increment();
                wrt = wrt.Increment();
            }
        }
        return seq;
    }
}
