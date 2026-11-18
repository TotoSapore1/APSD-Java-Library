package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.RemovableContainer;
import apsd.interfaces.containers.base.RemovableContainer;

/**
 * Interface: Sequence con supporto alla rimozione di un dato tramite posizione.
 */
public interface RemovableAtSequence<T extends RemovableAtSequence<T, Data>, Data> extends Sequence<T, Data>, RemovableContainer<T, Data> {
    // Must extend Sequence and RemovableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of RemovableAtSequence                         */
    /* ************************************************************************ */

    // RemoveAt
    default void RemoveAt(Natural pos) {
        this.AtNRemove(pos);
    }

    // AtNRemove
    abstract Data AtNRemove(Natural pos);

    // RemoveFirst
    default void RemoveFirst(Natural pos) {
        this.AtNRemove(Natural.ZERO);
    }

    // FirstNRemove
    default Data FirstNRemove() {
        return this.AtNRemove(Natural.ZERO);
    }


    // RemoveLast
    default void RemoveLast() {
        if (!this.IsEmpty()) {
            this.RemoveAt(Size().Decrement());
        } else this.RemoveAt(Natural.ZERO);
    }

    // LastNRemove
    default Data LastNRemove() {
        if (!this.IsEmpty()) {
            return this.AtNRemove(Size().Decrement());
        } else return this.AtNRemove(Natural.ZERO);
    }



    /* ************************************************************************ */
    /* Override specific member functions from RemovableContainer               */
    /* ************************************************************************ */

    // Remove
    @Override
    default boolean Remove(Data dat) {
        Natural pos = Search(dat);

        if (pos == null) {
            return false;
        } else this.RemoveAt(pos);
        return true;
    }
}
