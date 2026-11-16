package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.MutableIterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/**
 * Interface: Sequence & MutableIterableContainer con supporto alla scrittura tramite posizione.
 */
public interface MutableSequence<T extends MutableSequence<T, Data>, Data> extends Sequence<T, Data>, MutableIterableContainer<T, Data> {
    // Must extend Sequence and MutableIterableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of MutableSequence                             */
    /* ************************************************************************ */

    // SetAt
    default void SetAt(Data dat, Natural pos) {
        Long ind = ExcIfOutOfBound(pos);

        MutableForwardIterator<Data> itr = FIterator();
        itr.Next(ind);
        itr.SetCurrent(dat);
    }

    // GetNSetAt
    default Data GetNSetAt(Data newdat, Natural pos) {
        Data olddat = GetAt(pos);
        this.SetAt(newdat, pos);

        return olddat;
    }

    // SetFirst
    default void SetFirst(Data dat) {
        this.SetAt(dat, Natural.ZERO);
    }

    // GetNSetFirst
    default Data GetNSetFirst(Data newdat) {
        return GetNSetAt(newdat, Natural.ZERO);
    }

    // SetLast
    default void SetLast(Data dat) {
        if (this.IsEmpty()) {
            this.SetFirst(dat);
        } else this.SetAt(dat, Size().Decrement());
    }

    // GetNSetLast
    default Data GetNSetLast(Data newdat) {
        if (this.IsEmpty()) {
            return this.GetNSetFirst(newdat);
        } else return this.GetNSetAt(newdat, Size().Decrement());
    }

    // Swap
    default void Swap(Natural fst, Natural snd) {
        Data fstdat = GetAt(fst);
        Data snddat = GetNSetAt(fstdat, snd);

        SetAt(snddat,fst);
    }

}
