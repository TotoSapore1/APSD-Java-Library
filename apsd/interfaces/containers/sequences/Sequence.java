package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;

/**
 * Interface: IterableContainer con supporto alla lettura e ricerca tramite
 * posizione.
 */
public interface Sequence<T extends Sequence<T, Data>, Data> extends IterableContainer<T, Data> {
    // Must extend IterableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Sequence */
    /* ************************************************************************ */

    // GetAt
    default Data GetAt(Natural pos) {
        Long ind = this.ExcIfOutOfBound(pos);

        ForwardIterator<Data> itr = FIterator();
        itr.Next(ind);
        return itr.GetCurrent();
    }

    // GetFirst
    default Data GetFirst() {
        return this.GetAt(Natural.ZERO);
    }

    // GetLast
    default Data GetLast() {
        if (this.IsEmpty()) {
            return this.GetFirst();
        } else
            return this.GetAt(this.Size().Decrement());
    }

    // Search
    default Natural Search(Data dat) {
        final Box<Long> ind = new Box<>((long) -1);

        if (TraverseForward(curr -> {
            ind.Set(ind.Get() + 1);
            return (dat == null && curr == null || curr != null && curr.equals(dat));
        })) {
            return Natural.Of(ind.Get());
        }
        return null;
    }

    // IsInBound
    default boolean IsInBound(Natural num) {
        if (num == null) {
            return false;
        } else if (num.compareTo(Size()) < 0) {
            return true;
        }
        return false;
    }

    // ExcIfOutOfBound
    default long ExcIfOutOfBound(Natural num) {
        if (!this.IsInBound(num)) {
            throw new IndexOutOfBoundsException("l'indice inserito esce dalla struttura");
        } else
            return num.ToLong();
    }

    // IsEqual
    default boolean IsEqual(Sequence<?, Data> seq) {
        if (seq == null) {
            return false;
        }
        if (this == seq) {
            return true;
        }

        ForwardIterator<Data> itr1 = FIterator();
        ForwardIterator<Data> itr2 = seq.FIterator();

        while (itr1.IsValid() && itr2.IsValid()) {
            if (!itr1.DataNNext().equals(itr2.DataNNext())) {
                return false;
            }
        }

        return !(itr1.IsValid() || itr2.IsValid());
    }

    // SubSequence
    abstract T SubSequence(Natural from, Natural to);

}
