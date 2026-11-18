package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ReallocableContainer;

public interface Vector<T extends Vector<T, Data>, Data> extends ReallocableContainer<T>, MutableSequence<T, Data> {
    // Must extend ReallocableContainer and MutableSequence.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Vector                                      */
    /* ************************************************************************ */

    // ShiftLeft
    default void ShiftLeft(Natural pos) {
        ShiftLeft(pos, Natural.ONE);
    }

    default void ShiftLeft(Natural pos, Natural num) {
        ShiftLeft(pos, Size(), num);
    }

    default void ShiftLeft(Natural srt, Natural end, Natural num) {
        if (srt == null || end == null || num == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }


    }

    // ShiftFirstLeft


    // ShiftLastLeft


    // ShiftRight
    default void ShiftRight(Natural pos) {
        ShiftRight(pos, Natural.ONE);
    }

    default void ShiftRight(Natural pos, Natural num) {
        ShiftRight(pos, Size(), num);
    }

    default void ShiftRight(Natural srt, Natural end, Natural num) {
        if (srt == null || end == null || num == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }


    }

    // ShiftFirstRight


    // ShiftLastRight

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    // Size

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // SubSequence

}
