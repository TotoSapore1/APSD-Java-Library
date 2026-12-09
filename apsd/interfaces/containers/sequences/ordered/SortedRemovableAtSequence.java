package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;

/** Interface: RemovableAtSequence & OrderedSequence. */
public interface SortedRemovableAtSequence<T extends SortedRemovableAtSequence<T, Data>, Data extends Comparable<? super Data>>
        extends SortedSequence<T, Data>, OrderedRemovableAtSequence<T, Data> {
    // Must extend SortedSequence and OrderedRemovableAtSequence.
    // T must have a recursive bound.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Override specific member functions from OrderedRemovableContainer */
    /* ************************************************************************ */

    // MinNRemove
    @Override
    default Data MinNRemove() {
        if (IsEmpty()) {
            return null;
        } else
            return FirstNRemove();
    }

    // MaxNRemove
    @Override
    default Data MaxNRemove() {
        if (IsEmpty()) {
            return null;
        } else
            return LastNRemove();
    }

            //TODO override ????
    // PredecessorNRemove
    @Override
    default Data PredecessorNRemove(Data dat) {
        Natural pos = SearchPredecessor(dat);
        if (pos == null) {
            return null;
        } else
            return AtNRemove(pos);
    }

    // SuccessorNRemove
    @Override
    default Data SuccessorNRemove(Data dat) {
        Natural pos = SearchSuccessor(dat);
        if (pos == null) {
            return null;
        } else
            return AtNRemove(pos);
    }
}
