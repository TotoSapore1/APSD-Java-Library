package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

public interface Set<T extends Set<T, Data>, Data> extends Collection<T, Data> {
    // Must extend Collection.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Set                                         */
    /* ************************************************************************ */

    // IsEqual
    default boolean IsEqual(Set<?, Data> set) {
        if (set == null) {
            return false;
        }
        if (set == this) {
            return true;
        }
        if (set.Size().equals(this.Size())) {
            return !TraverseForward(dat -> {
                return !set.Exists(dat);
            });
        } else return false;
    }

    /* ************************************************************************ */
    /* Override specific member functions from TraversableContainer             */
    /* ************************************************************************ */

    // IsEqual
    @Override
    default boolean IsEqual(TraversableContainer<?, Data> con) {
        if (con == null) {
            return false;
        }
        if (con.Size().equals(this.Size())) {
            return !TraverseForward(dat -> {
                return !con.Multiplicity(dat).equals(Natural.ONE);
            });
        } else return false;
    }
    /* ************************************************************************ */
    /* Override specific member functions from Collection                       */
    /* ************************************************************************ */

    // Intersection
    @Override
    default void Intersection(Collection<?, Data> col) {

        if (col != this){
            Filter(dat -> {
                return col.Exists(dat);
            });
        }

    }


}
