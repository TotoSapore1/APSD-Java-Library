package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;


/**
 * Object: Abstract dynamic linear vector base implementation.
 */
abstract public class DynLinearVectorBase<T extends DynLinearVectorBase<T, Data>, Data> extends LinearVectorBase<T, Data> implements DynVector<T, Data> {
    // Must extend LinearVectorBase.
    // Must implement DynVector.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors                                                  */
    /* ************************************************************************ */

    // protected long size = 0L;
    protected long size = 0L;

    // DynLinearVectorBase()
    protected DynLinearVectorBase() {
        super();
    }

    // DynLinearVectorBase(Natural inicapacity)
    protected DynLinearVectorBase(Natural inicapacity) {
        super(inicapacity);
    }
    
    // DynLinearVectorBase(TraversableContainer<?, Data> con)
    protected DynLinearVectorBase(TraversableContainer<?, Data> con) {
        super(con);
        if (con != null) {
            size = con.Size().ToLong();
        }
    }

    /* ************************************************************************ */
    /* Specific member functions of DynLinearVectorBase                         */
    /* ************************************************************************ */

    // ArrayAlloc
    @Override
    protected void ArrayAlloc(Natural dim) {
        super.ArrayAlloc(dim);
        size = 0L;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container                        */
    /* ************************************************************************ */

    // Size
    @Override
    public Natural Size() {
        return Natural.Of(size);
    }

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer               */
    /* ************************************************************************ */

    // Clear
    @Override
    public void Clear() {
        super.Clear();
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

        int oldsize = (int) size;
        Data[] tmp = arr;
        ArrayAlloc(dim);

        int i = 0;
        int min = Math.min(arr.length, oldsize);

        while (i < min) {
            arr[i] = tmp[i];
            i++;
        }

        size = min;
    }

    /* ************************************************************************ */
    /* Override specific member functions from ResizableContainer               */
    /* ************************************************************************ */

    // Expand
    @Override
    public void Expand(Natural dim) {
        if (dim == null) {
            throw new NullPointerException("Il Naturale non puo essere null");
        }
        Grow(dim);
        size = size + dim.ToLong();
    }

    // Reduce
    @Override
    public void Reduce(Natural dim) {
        if (dim == null) {
            throw new NullPointerException("Il Naturale non puo essere null");
        }
        if (dim.ToLong() > size) {
            throw new ArithmeticException("La size non può diventare negativa");
        }

        size -= dim.ToLong();
        Shrink();
    }
}
