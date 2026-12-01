package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;

/**
 * Object: Abstract (static) linear vector base implementation.
 */
abstract public class LinearVectorBase<T extends LinearVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
    // Must extend VectorBase.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors                                                  */
    /* ************************************************************************ */

    // LinearVectorBase()
    protected LinearVectorBase() {
        super();
    }

    // LinearVectorBase(Natural inisize)
    protected LinearVectorBase(Natural inisize) {
        super(inisize);
    }

    // LinearVectorBase(TraversableContainer<?, Data> con)
    protected LinearVectorBase(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Override specific member functions from ReallocableContainer             */
    /* ************************************************************************ */

    // Realloc
    @Override
    public void Realloc(Natural dim) {
        if (dim == null) {
            throw new NullPointerException("Il Natural non puo essere Null");
        }

        Data[] tmp = arr;
        ArrayAlloc(dim);

        int i = 0;
        int min = Math.min(arr.length, tmp.length);

        while (i < min) {
            arr[i] = tmp[i];
            i++;
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence                         */
    /* ************************************************************************ */

    // GetAt
    @Override
    public Data GetAt(Natural pos) {
        int x = (int) ExcIfOutOfBound(pos);
        return arr[x];
    }

    /* ************************************************************************ */
    /* Override specific member functions from MutableSequence                  */
    /* ************************************************************************ */

    // SetAt
    @Override
    public void SetAt(Data dat, Natural pos) {
        int x = (int) ExcIfOutOfBound(pos);
        arr[x] = dat;
    }
}
