package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;

/** Object: Concrete sorted chain implementation on linked-list. */
public class LLSortedChain<Data extends Comparable<? super Data>> extends LLChainBase<LLSortedChain<Data>, Data>
        implements SortedChain<LLSortedChain<Data>, Data> {
    // Must extend LLChainBase.
    // Must implement SortedChain.
    // Data must extend Comparable.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // LLSortedChain()
    public LLSortedChain() {
        super();
    }

    // LLSortedChain(LLSortedChain<Data> chn)
    public LLSortedChain(LLSortedChain<Data> chn) {
        super(chn);
    }

    // LLSortedChain(TraversableContainer<?, Data> con)
    public LLSortedChain(TraversableContainer<?, Data> con) {
        super(con);
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Empty
    @Override
    public LLSortedChain<Data> Empty() {
        return new LLSortedChain<>();
    }

    /* ************************************************************************ */
    /* Specific member functions of LLSortedChain */
    /* ************************************************************************ */

    // PredFind
    protected LLNode<Data> PredFind(Data dat) {
        if (dat == null) {
            return null;
        }

        Box<LLNode<Data>> curr = headref;
        long lng = size.ToLong();
        LLNode<Data> pred = null;

        while (lng > 0) {
            long mid = lng / 2;
            Box<LLNode<Data>> next = curr;

            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            LLNode<Data> node = next.Get();

            if (node.Get().compareTo(dat) < 0) {
                pred = node;
                curr = node.GetNext();
                lng = lng - mid - 1;
            } else {
                lng = mid;
            }
        }
        return pred;
    }

    // PredPredFind
    protected LLNode<Data> PredPredFind(Data dat) {
        if (dat == null) {
            return null;
        }

        Box<LLNode<Data>> curr = headref;
        long lng = size.ToLong();
        LLNode<Data> prev = null;
        LLNode<Data> predpred = null;

        while (lng > 0) {
            long mid = lng / 2;
            LLNode<Data> prevNxt = prev;
            Box<LLNode<Data>> next = curr;

            for (long i = 0; i < mid; i++) {
                prevNxt = next.Get();
                next = prevNxt.GetNext();
            }

            LLNode<Data> node = next.Get();

            if (node.Get().compareTo(dat) < 0) {
                predpred = prevNxt;
                prev = node;
                curr = node.GetNext();
                lng = lng - mid - 1;
            } else {
                lng = mid;
            }
        }
        return predpred;
    }

    // PredSuccFind
    protected LLNode<Data> PredSuccFind(Data dat) {
        if (dat == null) {
            return null;
        }

        Box<LLNode<Data>> curr = headref;
        long lng = size.ToLong();
        LLNode<Data> pred = null;

        while (lng > 0) {
            long mid = lng / 2;
            Box<LLNode<Data>> next = curr;

            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            LLNode<Data> node = next.Get();

            if (node.Get().compareTo(dat) <= 0) {
                pred = node;
                curr = node.GetNext();
                lng = lng - mid - 1;
            } else {
                lng = mid;
            }
        }
        return pred;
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

        LLNode<Data> pred = PredFind(dat);
        Box<LLNode<Data>> curr = (pred == null ? headref : pred.GetNext());
        LLNode<Data> newNode = new LLNode<>(dat, curr.Get());

        curr.Set(newNode);
        if (tailref.Get() == pred) {
            tailref.Set(newNode);
        }
        size.Increment();
        return true;
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableContainer */
    /* ************************************************************************ */

    // Remove
    @Override
    public boolean Remove(Data dat) {
        if (dat == null) {
            return false;
        }

        LLNode<Data> pred = PredFind(dat);
        Box<LLNode<Data>> curr = (pred == null ? headref : pred.GetNext());
        LLNode<Data> node = curr.Get();

        if (node != null && node.Get().equals(dat)) {
            curr.Set(node.GetNext().Get());
            if (tailref.Get() == node) {
                tailref.Set(pred);
            }
            size.Decrement();
            return true;
        }
        return false;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // Search
    @Override
    public Natural Search(Data dat) {
        if (dat == null) {
            return null;
        }

        Box<LLNode<Data>> curr = headref;
        long lng = size.ToLong();
        long pos = 0;
        while (lng > 0) {
            long mid = lng / 2;
            Box<LLNode<Data>> next = curr;

            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            int cmp = next.Get().Get().compareTo(dat);
            if (cmp == 0) {
                return Natural.Of(pos + mid);
            } else if (cmp < 0) {

                curr = next.Get().GetNext();
                pos += mid + 1;
                lng -= mid + 1;

            } else {

                lng = mid;
            }
        }
        return null;
    }

    /* ************************************************************************ */
    /* Override specific member functions from SortedSequence */
    /* ************************************************************************ */

    // SearchPredecessor
    @Override
    public Natural SearchPredecessor(Data dat) {
        if (dat == null) {

            return null;
        }
        Box<LLNode<Data>> curr = headref;
        long lng = size.ToLong();
        long pos = 0;
        long best = -1L;

        while (lng > 0) {
            long mid = lng / 2;
            Box<LLNode<Data>> next = curr;

            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }

            if (next.Get().Get().compareTo(dat) < 0) {

                best = pos + mid;
                curr = next.Get().GetNext();
                pos += mid + 1;
                lng -= mid + 1;

            } else {
                lng = mid;
            }
        }
        return (best >= 0 ? Natural.Of(best) : null);
    }

    // SearchSuccessor
    @Override
    public Natural SearchSuccessor(Data dat) {
        if (dat == null) {
            return null;
        }

        Box<LLNode<Data>> curr = headref;
        long lng = size.ToLong();
        long pos = 0;
        long best = -1L;

        while (lng > 0) {
            long mid = lng / 2;
            Box<LLNode<Data>> next = curr;

            for (long i = 0; i < mid; i++) {
                next = next.Get().GetNext();
            }
            if (next.Get().Get().compareTo(dat) > 0) {

                best = pos + mid;
                lng = mid;

            } else {

                curr = next.Get().GetNext();
                pos += mid + 1;
                lng -= mid + 1;

            }
        }
        return (best >= 0 ? Natural.Of(best) : null);
    }

    /* ************************************************************************ */
    /* Override specific member functions from OrderedSet */
    /* ************************************************************************ */

    // Predecessor
    @Override
    public Data Predecessor(Data dat) {
        if (dat == null || headref.IsNull()) {
            return null;
        }
        LLNode<Data> pred = PredFind(dat);

        if (pred != null) {
            return pred.Get();
        } else
            return null;
    }

    // RemovePredecessor
    @Override
    public void RemovePredecessor(Data dat) {
        PredecessorNRemove(dat);
    }

    // PredecessorNRemove
    @Override
    public Data PredecessorNRemove(Data dat) {
        if (dat == null || headref.IsNull()) {
            return null;
        }
        LLNode<Data> predpred = PredPredFind(dat);

        Box<LLNode<Data>> curr;
        if (predpred == null) {
            curr = headref;
        } else
            curr = predpred.GetNext();

        LLNode<Data> node = curr.Get();
        if (node == null || node.Get().compareTo(dat) >= 0) {
            return null;
        }

        curr.Set(node.GetNext().Get());
        if (tailref.Get() == node) {
            tailref.Set(predpred);
        }

        size.Decrement();
        return node.Get();
    }

    // Successor
    @Override
    public Data Successor(Data dat) {
        if (dat == null || headref.IsNull()) {
            return null;
        }
        LLNode<Data> pred = PredSuccFind(dat);

        Box<LLNode<Data>> curr;
        if (pred == null) {
            curr = headref;
        } else
            curr = pred.GetNext();

        if (!curr.IsNull()) {
            return curr.Get().Get();
        } else
            return null;
    }

    // RemoveSuccessor
    @Override
    public void RemoveSuccessor(Data dat) {
        SuccessorNRemove(dat);
    }

    // SuccessorNRemove
    @Override
    public Data SuccessorNRemove(Data dat) {
        if (dat == null || headref.IsNull()) {
            return null;
        }
        LLNode<Data> pred = PredSuccFind(dat);

        Box<LLNode<Data>> curr;
        if (pred == null) {
            curr = headref;
        } else
            curr = pred.GetNext();

        LLNode<Data> node = curr.Get();
        if (node == null) {
            return null;
        }

        curr.Set(node.GetNext().Get());
        if (tailref.Get() == node) {
            tailref.Set(pred);
        }

        size.Decrement();
        return node.Get();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Chain */
    /* ************************************************************************ */

    // InsertIfAbsent
    @Override
    public boolean InsertIfAbsent(Data dat) {
        if (dat == null) {
            return false;
        }

        LLNode<Data> pred = PredFind(dat);

        Box<LLNode<Data>> curr;
        if (pred == null) {
            curr = headref;
        } else
            curr = pred.GetNext();

        LLNode<Data> node = curr.Get();

        if (node != null && node.Get().equals(dat)) {
            return false;
        }

        LLNode<Data> newNode = new LLNode<>(dat, node);
        curr.Set(newNode);

        if (tailref.Get() == pred) {
            tailref.Set(newNode);
        }

        size.Increment();
        return true;
    }

    // RemoveOccurrences
    @Override
    public void RemoveOccurrences(Data dat) {
        if (dat == null || headref.IsNull()) {
            return;
        }

        LLNode<Data> pred = PredFind(dat);

        Box<LLNode<Data>> startBox;
        if (pred == null) {
            startBox = headref;
        } else
            startBox = pred.GetNext();

        LLNode<Data> first = startBox.Get();
        if (first == null || !first.Get().equals(dat))
            return;

        LLNode<Data> last = PredSuccFind(dat);
        LLNode<Data> after = last.GetNext().Get();

        LLNode<Data> scan = first;
        while (scan != after) {
            size.Decrement();
            scan = scan.GetNext().Get();
        }

        startBox.Set(after);
        if (tailref.Get() == last) {
            tailref.Set(pred);
        }
    }
}
