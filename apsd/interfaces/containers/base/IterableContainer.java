package apsd.interfaces.containers.base;

import apsd.interfaces.traits.Predicate;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;

/**
 * Interface: TraversableContainer con supporto all'iterazione.
 */
public interface IterableContainer<T extends IterableContainer<T, Data>, Data> extends TraversableContainer<T, Data> {
    // Must extend TraversableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of IterableContainer                           */
    /* ************************************************************************ */

    // FIterator
    abstract ForwardIterator<Data> FIterator();

    // BIterator
    abstract BackwardIterator<Data> BIterator();

    /* ************************************************************************ */
    /* Override specific member functions from TraversableContainer             */
    /* ************************************************************************ */

    // TraverseForward
    @Override
    default boolean TraverseForward(Predicate<Data> pred) {
        return FIterator().ForEachForward(pred);
    }

    // TraverseBackward
    @Override
    default boolean TraverseBackward(Predicate<Data> pred) {
        return BIterator().ForEachBackward(pred);
    }
}
