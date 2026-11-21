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

    default void ShiftLeft(Natural srt, Natural end, Natural num) {  //TODO quanto fa piú schifo utilizzare i natural?
        if (srt == null || end == null || num == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }

        if (num.IsNotZero() && end.compareTo(srt) > 0 && end.compareTo(Size()) <= 0) {
            long lngwrt = (srt.ToLong() - num.ToLong());

            Natural wrt;

            if (lngwrt < 0) {
                wrt = Natural.ZERO;
            } else wrt = Natural.Of(lngwrt);

            long rdr = wrt.ToLong() + num.ToLong();

            while (rdr < end.ToLong()) {
                SetAt(GetAt(Natural.Of(rdr)), wrt);

                rdr++;
                wrt = wrt.Increment();
            }

            while (wrt.compareTo(end) < 0) {
                SetAt(null, wrt);
                wrt = wrt.Increment();
            }
        }
    }

    // ShiftFirstLeft
    default void ShiftFirstLeft() {
        ShiftLeft(Natural.ZERO);
    }

    // ShiftLastLeft
    default void ShiftLastLeft() {
        if (IsEmpty()) {
            ShiftLeft(Natural.ZERO);
        } else ShiftLeft(Size().Decrement());
    }

    // ShiftRight
    default void ShiftRight(Natural pos) {
        ShiftRight(pos, Natural.ONE);
    }

    default void ShiftRight(Natural pos, Natural num) {
        ShiftRight(pos, Size(), num);
    }

    default void ShiftRight(Natural srt, Natural end, Natural num) {  //TODO quanto fa piú schifo utilizzare i natural?
        if (srt == null || end == null || num == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }

        if (num.IsNotZero() && end.compareTo(srt) > 0 && end.compareTo(Size()) <= 0) {
            Natural wrt = Natural.Of((end.ToLong() + num.ToLong()) - 1);

            if (wrt.compareTo(Size()) >= 0) {
                wrt = Size().Decrement();
            }

            long rdr = wrt.ToLong() - num.ToLong();

            while (rdr >= srt.ToLong()) {
                SetAt(GetAt(Natural.Of(rdr)), wrt);

                rdr--;
                wrt = wrt.Decrement();
            }

            while (wrt.compareTo(srt) >= 0) {
                SetAt(null, wrt);
                if (wrt.IsZero()) break;
                wrt = wrt.Decrement();
            }
        }
    }

    // ShiftFirstRight
    default void ShiftFirstRight() {
        ShiftRight(Natural.ZERO);
    }

    // ShiftLastRight
    default void ShiftLastRight() {
        if (IsEmpty()) {
            ShiftRight(Natural.ZERO);
        } else ShiftRight(Size().Decrement());
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    // Size
    @Override
    default Natural Size() {
        return FoldForward((dat, acc) -> {
            return acc.Increment();
        }, Natural.ZERO);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // SubSequence
    @Override
    default T SubSequence(Natural from, Natural to) {
        if (from == null || to == null) {
            throw new NullPointerException("I numeri Naturali non possono essere Null");
        }

        T seq = Empty();

        if (from.compareTo(to) <= 0 && to.compareTo(Size()) < 0) { //TODO SetAt al posto di InsertAt?
            seq.Realloc(Natural.Of(to.ToLong() - from.ToLong() + 1));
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
