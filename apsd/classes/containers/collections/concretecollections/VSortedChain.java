package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;

/** Object: Concrete set implementation via (dynamic circular) vector. */
public class VSortedChain<Data extends Comparable<? super Data>> extends VChainBase<VSortedChain<Data>, Data>
        implements SortedChain<VSortedChain<Data>, Data> {
    // Must extend VChainBase.
    // Must implement SortedChain.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // VSortedChain()
    public VSortedChain() {
        super();
    }

    // VSortedChain(TraversableContainer<?, Data> con)
    public VSortedChain(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Empty
    @Override
    public VSortedChain<Data> Empty() {
        return new VSortedChain<>();
    }

    /* ************************************************************************ */
    /* Override specific member functions from InsertableContainer */
    /* ************************************************************************ */

    // Insert
    @Override
    public boolean Insert(Data dat) {
        if (dat == null) {
            return false;
        }

        Natural pred = SearchPredecessor(dat);
        if (pred == null) {
            pred = Natural.ZERO;
        } else
            pred = pred.Increment();

        vec.InsertAt(dat, pred);
        return true;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Chain */
    /* ************************************************************************ */

    // InsertIfAbsent
    @Override
    public boolean InsertIfAbsent(Data dat) {
        if (dat == null)
            return false;

        Natural pred = SearchPredecessor(dat);
        if (pred == null) {
            pred = Natural.ZERO;
        } else
            pred = pred.Increment();

        if (pred.compareTo(Size()) < 0 && GetAt(pred).compareTo(dat) == 0)
            return false;

        vec.InsertAt(dat, pred);
        return true;
    }

    // RemoveOccurrences
    @Override
    public void RemoveOccurrences(Data dat) {
        if (dat == null)
            return;

        Natural pred = SearchPredecessor(dat);
        Natural succ = SearchSuccessor(dat);

        long start;
        long end;

        if (pred == null) {
            start = 0L;
        } else
            start = pred.ToLong() + 1L;

        if (succ == null) {
            end = Size().ToLong();
        } else
            end = succ.ToLong();

        long count = end - start;

        if (count > 0L) {
            if (end < Size().ToLong()) {
                vec.ShiftLeft(Natural.Of(end), Natural.Of(count));
            }
            vec.Reduce(Natural.Of(count));
        }
    }

}
