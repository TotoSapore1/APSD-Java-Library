package apsd.interfaces.containers.collections.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.sequences.ordered.SortedRemovableAtSequence;

public interface SortedChain<T extends SortedChain<T, Data>, Data extends Comparable<? super Data>>
        extends OrderedChain<T, Data>, SortedRemovableAtSequence<T, Data> {
    // Must extend OrderedChain and SortedRemovableAtSequence.
    // T must have a recursive bound.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Specific member functions of SortedChain */
    /* ************************************************************************ */

    // Intersection
    default void Intersection(SortedChain<?, Data> chn) {
        if (chn == null || chn == this)
            return;
        long i = 0L;
        ForwardIterator<Data> itr2 = chn.FIterator();

        while (i < Size().ToLong() && itr2.IsValid()) {
            Data dat1 = GetAt(Natural.Of(i));
            Data dat2 = itr2.GetCurrent();
            int cmp = dat1.compareTo(dat2);

            if (cmp < 0)
                RemoveAt(Natural.Of(i));
            else if (cmp > 0)
                itr2.Next();
            else {
                i++;
                itr2.Next();
            }
        }
        while (i < Size().ToLong()) {
            RemoveAt(Natural.Of(i));
        }
    }
    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // Search
    default Natural Search(Data dat) {
        return SortedRemovableAtSequence.super.Search(dat);
    }

}
