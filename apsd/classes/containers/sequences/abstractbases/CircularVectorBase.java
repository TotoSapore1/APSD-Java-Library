package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/**
 * Object: Abstract (static) circular vector base implementation.
 */
abstract public class CircularVectorBase<T extends CircularVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
    // Must extend VectorBase.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors                                                  */
    /* ************************************************************************ */

    // protected long start = 0L;
    protected long start = 0L;

    // CircularVectorBase()
    public CircularVectorBase() {
        super();
    }

    // CircularVectorBase(Natural inisize)
    public CircularVectorBase(Natural inisize) {
        super(inisize);
    }

    // CircularVectorBase(TraversableContainer<?, Data> con)
    public CircularVectorBase(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Specific member functions of CircularVectorBase                          */
    /* ************************************************************************ */

    // ArrayAlloc
    @Override
    protected void ArrayAlloc(Natural dim) {
        super.ArrayAlloc(dim);
        start = 0L;
    }

    /* ************************************************************************ */
    /* Override specific member functions from ReallocableContainer             */
    /* ************************************************************************ */

    // Realloc
    @Override
    public void Realloc(Natural newsize) {
        if (newsize == null) {
            throw new NullPointerException("iL natural non puo essere null");
        }

        Data[] tmp = arr;
        long tmpstart = start;
        ArrayAlloc(newsize);

        int i = 0;
        int min = Math.min(arr.length, tmp.length);

        while (i < min) {
            arr[i] = tmp[(int) ((tmpstart + i) % Capacity().ToLong())];
            i++;
        }

    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // GetAt
    @Override
    public Data GetAt(Natural pos) {
        long index = ExcIfOutOfBound(pos);

        return arr[(int) ((start + index) % Capacity().ToLong())];
    }

    /* ************************************************************************ */
    /* Override specific member functions from MutableSequence                  */
    /* ************************************************************************ */

    // SetAt
    @Override
    public void SetAt(Data dat, Natural pos) {
        long index = ExcIfOutOfBound(pos);

        arr[(int) ((start + index) % Capacity().ToLong())] = dat;
    }

    /* ************************************************************************ */
    /* Specific member functions of Vector                                      */
    /* ************************************************************************ */

    // ShiftLeft

    // ShiftRight
    @Override
    public void ShiftRight(Natural pos, Natural num){
        if (pos == null || num == null){
            throw new NullPointerException("I numeri naturali non possono essere null");
        }

        if (pos >= Size() || num == 0 || num >= Size() - pos || pos >= Size() - pos - num){
            super.ShiftRight(pos, num);
            return;
        }

        long newstart = (start - num + Capacity()) % Capacity();

        for (int i = 0; i < ; i++) {

        }

    }

}
