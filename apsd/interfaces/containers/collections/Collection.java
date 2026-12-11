package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.base.RemovableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.traits.Predicate;

public interface Collection<T extends Collection<T, Data>, Data> extends ClearableContainer<T>,
        InsertableContainer<T, Data>, RemovableContainer<T, Data>, IterableContainer<T, Data> {
    // Must extend ClearableContainer, InsertableContainer, RemovableContainer, and
    // IterableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Collection */
    /* ************************************************************************ */

    // InsertIfAbsent
    default boolean InsertIfAbsent(Data dat) {
        if (dat == null) {
            return false;
        }

        if (!Exists(dat)) {
            return Insert(dat);
        } else
            return false;
    }

    // RemoveOccurrences
    default void RemoveOccurrences(Data dat) {
        if (dat != null) {
            Filter(curr -> {
                return !dat.equals(curr);
            });
        }
    }

    // Filter
    default boolean Filter(Predicate<Data> fun) {
        if (fun == null) {
            return false;
        }

        boolean flag = false;

        while (TraverseForward(dat -> {
            if (fun.Apply(dat)) {
                return false;
            } else
                return Remove(dat);
        })) {
            flag = true;
        }
        return flag;
    }

    // Union
    default void Union(Collection<?, Data> col) {
        if (col != null && col != this) {
            AllInserted(col);
        }
    }

    // Difference
    default void Difference(Collection<?, Data> col) {
        if (col != null) {
            AllRemoved(col);
        }
    }

    // Intersection
    default void Intersection(Collection<?, Data> col) {
        if (col == null || col == this) {
            return;
        }
        Filter(dat -> {
            return Multiplicity(dat).compareTo(col.Multiplicity(dat)) <= 0;
        });
    }

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer */
    /* ************************************************************************ */

    // Clear
    @Override
    default void Clear() {
        Filter(dat -> false);
    }

}
