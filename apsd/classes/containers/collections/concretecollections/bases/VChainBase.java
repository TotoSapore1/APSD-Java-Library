package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract list base implementation on (dynamic circular) vector. */
abstract public class VChainBase<T extends VChainBase<T, Data>, Data> implements Chain<T, Data> {
    // Must implement Chain.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // protected DynVector<?, Data> vec = new DynCircularVector<>();
    protected DynVector<?, Data> vec = new DynCircularVector<>();

    // VChainBase()
    protected VChainBase() {
    }

    // VChainBase(TraversableContainer<?, Data> con)
    protected VChainBase(TraversableContainer<?, Data> con) {
        vec.AllInserted(con);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Size
    @Override
    public Natural Size() {
        return vec.Size();
    }

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer */
    /* ************************************************************************ */

    // Clear
    @Override
    public void Clear() {
        vec.Clear();
    }

    /* ************************************************************************ */
    /* Override specific member functions from IterableContainer */
    /* ************************************************************************ */

    // FIterator
    @Override
    public ForwardIterator<Data> FIterator() {
        return vec.FIterator();
    }

    // BIterator
    @Override
    public BackwardIterator<Data> BIterator() {
        return vec.BIterator();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // GetAt
    @Override
    public Data GetAt(Natural pos) {
        return vec.GetAt(pos);
    }

    // SubSequence
    @Override
    public T SubSequence(Natural from, Natural to) {
        T sub = Empty();
        sub.vec = vec.SubSequence(from, to);
        return sub;
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableAtSequence */
    /* ************************************************************************ */

    // AtNRemove
    @Override
    public Data AtNRemove(Natural pos) {
        return vec.AtNRemove(pos);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Collection */
    /* ************************************************************************ */

    // Filter
    @Override
    public boolean Filter(Predicate<Data> fun) {
        if (fun == null) {
            return false;
        }

        long nullcnt = 0L;
        MutableForwardIterator<Data> wrt = vec.FIterator();

        while (wrt.IsValid()) {
            if (!fun.Apply(wrt.GetCurrent())) {
                wrt.SetCurrent(null);
                nullcnt++;
            }
            wrt.Next();
        }

        if (nullcnt != 0L) {
            wrt.Reset();
            MutableForwardIterator<Data> rdr = vec.FIterator();

            while (rdr.IsValid()) {
                if (rdr.GetCurrent() != null) {
                    Data dat = rdr.GetCurrent();
                    rdr.SetCurrent(null);
                    wrt.SetCurrent(dat);
                    wrt.Next();
                }
                rdr.Next();
            }

            vec.Reduce(Natural.Of(nullcnt));
            return true;
        }
        return false;
    }
}
