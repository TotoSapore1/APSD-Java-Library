package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.Vector;

/**
 * Object: Abstract vector base implementation.
 */
abstract public class VectorBase<T extends VectorBase<T, Data>, Data> implements Vector<T, Data> {
    // Must implement Vector.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors                                                  */
    /* ************************************************************************ */

    // protected Data[] arr = null;
    protected Data[] arr = null;

    // VectorBase()
    protected VectorBase() {
        ArrayAlloc(Natural.ZERO);
    }

    // VectorBase(Natural inisize)
    protected VectorBase(Natural inisize) {
        ArrayAlloc(inisize);
    }

    // VectorBase(TraversableContainer<?, Data> con)
    protected VectorBase(TraversableContainer<?, Data> con) {
        if (con == null) {
            throw new NullPointerException("Il contenitore é null");
        }

        ArrayAlloc(con.Size());

        con.FoldForward((dat, acc) -> {
            arr[acc] = dat;
            return acc + 1;
        }, 0);
    }

    /* ************************************************************************ */
    /* Specific member functions of VectorBase                                  */
    /* ************************************************************************ */

    protected void ArrayAlloc(Natural size) {
        if (size == null) {
            throw new NullPointerException("Un natural non puó essere Null");
        }
        arr = (Data[]) new Object[(int) size.ToLong()];
    }

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer               */
    /* ************************************************************************ */

    // Clear
    @Override
    public void Clear() {
        ArrayAlloc(Natural.ZERO);
    }

    /* ************************************************************************ */
    /* Override specific member functions from ResizableContainer               */
    /* ************************************************************************ */

    // Capacity
    @Override
    public Natural Capacity() {
        return Natural.Of(arr.length);
    }

    /* ************************************************************************ */
    /* Override specific member functions from IterableContainer                */
    /* ************************************************************************ */

    // VectorFIterator
    protected class VectorFIterator implements MutableForwardIterator<Data> {

        protected long curr = 0L;

        @Override
        public Data DataNNext() {
            if (!IsValid()) {
                throw new IndexOutOfBoundsException("Posizione fuori dal limite");
            }
            Data temp = GetCurrent();
            curr++;
            return temp;
        }

        @Override
        public void SetCurrent(Data dat) {
            if (!IsValid()) {
                throw new IndexOutOfBoundsException("Posizione fuori dal limite");
            } else SetAt(dat, Natural.Of(curr));
        }

        @Override
        public boolean IsValid() {
            if (curr >= 0 && curr < Size().ToLong()) {
                return true;
            } else return false;
        }

        @Override
        public void Reset() {
            curr = 0L;
        }

        @Override
        public Data GetCurrent() {
            if (!IsValid()) {
                throw new IndexOutOfBoundsException("Posizione fuori dal limite");
            } else return GetAt(Natural.Of(curr));
        }
    }

    // FIterator
    @Override
    public MutableForwardIterator<Data> FIterator() {
        return new VectorFIterator();
    }

    // VectorBIterator
    protected class VectorBIterator implements MutableBackwardIterator<Data> {

        protected long curr = Size().ToLong() - 1L;;

        @Override
        public Data DataNPrev() {
            if (!IsValid()) {
                throw new IndexOutOfBoundsException("Posizione fuori dal limite");
            }
            Data temp = GetCurrent();
            curr--;
            return temp;
        }

        @Override
        public void SetCurrent(Data dat) {
            if (!IsValid()) {
                throw new IndexOutOfBoundsException("Posizione fuori dal limite");
            } else SetAt(dat, Natural.Of(curr));
        }

        @Override
        public boolean IsValid() {
            if (curr >= 0 && curr < Size().ToLong()) {
                return true;
            } else return false;
        }

        @Override
        public void Reset() {
            curr = Size().ToLong() -1L;
        }

        @Override
        public Data GetCurrent() {
            if (!IsValid()) {
                throw new IndexOutOfBoundsException("Posizione fuori dal limite");
            } else return GetAt(Natural.Of(curr));
        }
    }

    // BIterator
    @Override
    public MutableBackwardIterator<Data> BIterator() {
        return new VectorBIterator();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // GetAt
    @Override
    abstract public Data GetAt(Natural pos);

    /* ************************************************************************ */
    /* Override specific member functions from MutableSequence                  */
    /* ************************************************************************ */

    // SetAt
    @Override
    abstract public void SetAt(Data dat, Natural pos);
}
