package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract chain base implementation on linked-list. */
abstract public class LLChainBase<T extends LLChainBase<T, Data>, Data> implements Chain<T, Data> {
    // Must implement Chain.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Fields and constructors */
    /* ************************************************************************ */

    // protected final MutableNatural size = new MutableNatural();
    protected final MutableNatural size = new MutableNatural();
    // protected final Box<LLNode<Data>> headref = new Box<>();
    protected final Box<LLNode<Data>> headref = new Box<>();
    // protected final Box<LLNode<Data>> tailref = new Box<>();
    protected final Box<LLNode<Data>> tailref = new Box<>();

    // LLChainBase()
    protected LLChainBase() {
        size.Zero();
    }

    // LLChainBase(TraversableContainer<?, Data> con)
    protected LLChainBase(TraversableContainer<?, Data> con) {
        size.Zero();
        if (con != null) {
            AllInserted(con);
        }
    }

    /* ************************************************************************ */
    /* Specific member functions of LLChainBase */
    /* ************************************************************************ */

    // ListFRefIterator
    protected class ListFRefIterator implements ForwardIterator<Box<LLNode<Data>>> {

        protected Box<LLNode<Data>> curr = headref;

        public ListFRefIterator() {
        }

        public ListFRefIterator(Box<LLNode<Data>> box) {
            curr = box;
        }

        @Override
        public boolean IsValid() {
            return !curr.IsNull();
        }

        @Override
        public void Reset() {
            curr = headref;
        }

        @Override
        public Box<LLNode<Data>> GetCurrent() {
            if (!IsValid()) {
                throw new NullPointerException("Puntatore non valido");
            }
            return curr;
        }

        @Override
        public Box<LLNode<Data>> DataNNext() {
            if (!IsValid()) {
                throw new NullPointerException("Puntatore non valido");
            }

            Box<LLNode<Data>> next = GetCurrent();
            curr = curr.Get().GetNext();
            return next;
        }
    }

    // FRefIterator
    protected ForwardIterator<Box<LLNode<Data>>> FRefIterator() {
        return new ListFRefIterator();
    }

    // ListBRefIterator
    protected class ListBRefIterator implements BackwardIterator<Box<LLNode<Data>>> {

        protected long curr = -1L;
        protected Vector<Box<LLNode<Data>>> vec = null;

        public ListBRefIterator() {
            Reset();
        }

        public ListBRefIterator(ListBRefIterator ref) {
            curr = ref.curr;
            if (ref.vec != null) {
                vec = new Vector<>(ref.vec);
            } else
                vec = null;
        }

        @Override
        public boolean IsValid() {
            if (curr < 0 || curr >= Size().ToLong()) {
                return false;
            } else
                return true;
        }

        @Override
        public void Reset() {
            curr = -1L;

            if (Size().IsNotZero()) {
                vec = new Vector<>(Size());
                ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
                while (itr.IsValid()) {
                    vec.SetAt(itr.DataNNext(), Natural.Of(++curr));
                }
            } else
                vec = null;
        }

        @Override
        public Box<LLNode<Data>> GetCurrent() {
            if (!IsValid()) {
                throw new NullPointerException("Puntatore non valido");
            }

            return vec.GetAt(Natural.Of(curr));
        }

        @Override
        public Box<LLNode<Data>> DataNPrev() {
            if (!IsValid()) {
                throw new NullPointerException("Puntatore non valido");
            }

            return vec.GetAt(Natural.Of(curr--));
        }
    }

    // BRefIterator
    protected BackwardIterator<Box<LLNode<Data>>> BRefIterator() {
        return new ListBRefIterator();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Size
    @Override
    public Natural Size() {
        return Natural.Of(size);
    }

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer */
    /* ************************************************************************ */

    // Clear
    public void Clear() {
        size.Zero();
        headref.Set(null);
        tailref.Set(null);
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
        final Box<LLNode<Data>> prev = new Box<>();
        return FRefIterator().ForEachForward(box -> {
            LLNode<Data> node = box.Get();
            if (node.Get().equals(dat)) {
                box.Set(node.GetNext().Get());
                if (tailref.Get() == node) {
                    tailref.Set(prev.Get());
                }
                size.Decrement();
                return true;
            }
            prev.Set(node);
            return false;
        });
    }

    /* ************************************************************************ */
    /* Override specific member functions from IterableContainer */
    /* ************************************************************************ */

    // ListFIterator
    protected class ListFIterator implements MutableForwardIterator<Data> {

        protected final ForwardIterator<Box<LLNode<Data>>> itr;

        public ListFIterator() {
            itr = FRefIterator();
        }

        public ListFIterator(ListFIterator itr2) {
            itr = itr2.itr;
        }

        @Override
        public boolean IsValid() {
            return itr.IsValid();
        }

        @Override
        public void Reset() {
            itr.Reset();
        }

        @Override
        public Data GetCurrent() {
            return itr.GetCurrent().Get().Get();
        }

        @Override
        public Data DataNNext() {
            return itr.DataNNext().Get().Get();
        }

        @Override
        public void SetCurrent(Data dat) {
            if (dat == null) {
                throw new IllegalArgumentException("Il dato non puo essere null");
            }

            itr.GetCurrent().Get().Set(dat);
        }
    }

    // FIterator
    public ForwardIterator<Data> FIterator() {
        return new ListFIterator();
    }

    // ListBIterator
    protected class ListBIterator implements MutableBackwardIterator<Data> {

        protected final BackwardIterator<Box<LLNode<Data>>> itr;

        public ListBIterator() {
            itr = BRefIterator();
        }

        public ListBIterator(ListBIterator itr2) {
            itr = itr2.itr;
        }

        @Override
        public boolean IsValid() {
            return itr.IsValid();
        }

        @Override
        public void Reset() {
            itr.Reset();
        }

        @Override
        public Data GetCurrent() {
            return itr.GetCurrent().Get().Get();
        }

        @Override
        public Data DataNPrev() {
            return itr.DataNPrev().Get().Get();
        }

        @Override
        public void SetCurrent(Data dat) {
            if (dat == null) {
                throw new IllegalArgumentException("Il dato non puo essere null");
            }

            itr.GetCurrent().Get().Set(dat);
        }
    }

    // BIterator
    public BackwardIterator<Data> BIterator() {
        return new ListBIterator();
    }

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // GetFirst
    @Override
    public Data GetFirst() {
        if (Size().IsNotZero()) {
            return headref.Get().Get();
        } else
            throw new IndexOutOfBoundsException("Lista vuota");
    }

    // GetLast
    @Override
    public Data GetLast() {
        if (Size().IsNotZero()) {
            return tailref.Get().Get();
        } else
            throw new IndexOutOfBoundsException("Lista vuota");
    }

    // SubSequence
    @Override
    public T SubSequence(Natural from, Natural to) { // TODO
        long idxFrom = ExcIfOutOfBound(from);
        long idxTo = ExcIfOutOfBound(to);

        T subseq = Empty();
        if (idxFrom > idxTo) {
            return subseq;
        }

        Box<Long> curIdx = new Box<>(0L);
        TraverseForward(dat -> {
            long i = curIdx.Get();
            if (i > idxTo) {
                return true;
            }
            if (i >= idxFrom) {
                subseq.Insert(dat);
            }
            curIdx.Set(i + 1);
            return false;
        });
        return subseq;
    }

    /* ************************************************************************ */
    /* Override specific member functions from RemovableAtSequence */
    /* ************************************************************************ */

    // RemoveFirst
    @Override
    public void RemoveFirst() {
        FirstNRemove();
    }

    // RemoveLast
    @Override
    public void RemoveLast() {
        LastNRemove();
    }

    // AtNRemove
    @Override
    public Data AtNRemove(Natural pos) {
        long lpos = ExcIfOutOfBound(pos);

        if (lpos == 0L) {
            return FirstNRemove();
        }
        if (lpos == Size().ToLong() - 1L) {
            return LastNRemove();
        }

        ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
        itr.Next(lpos);

        Box<LLNode<Data>> box = itr.GetCurrent();
        LLNode<Data> node = box.Get();

        box.Set(node.GetNext().Get());
        size.Decrement();
        return node.Get();
    }

    // FirstNRemove
    @Override
    public Data FirstNRemove() {
        if (Size().IsZero()) {
            throw new IndexOutOfBoundsException("lista vuota");
        }

        LLNode<Data> node = headref.Get();

        if (Size().IsOne()) { // TODO vedere sto fatto di ISone

            headref.Set(null);
            tailref.Set(null);

        } else
            headref.Set(node.GetNext().Get());

        size.Decrement();
        return node.Get();
    }

    // LastNRemove
    @Override
    public Data LastNRemove() {
        if (Size().IsZero()) {
            throw new IndexOutOfBoundsException("lista vuota");
        }

        if (headref.Get() == tailref.Get()) {
            return FirstNRemove();
        }
        BackwardIterator<Box<LLNode<Data>>> itr = BRefIterator();
        Box<LLNode<Data>> lastBox = itr.DataNPrev();
        Data dat = lastBox.Get().Get();

        lastBox.Set(null);
        tailref.Set(itr.GetCurrent().Get());

        size.Decrement();
        return dat;
    }

    /* ************************************************************************ */
    /* Override specific member functions from Collection */
    /* ************************************************************************ */

    // Filter
    @Override
    public boolean Filter(Predicate<Data> fun) { // TODO
        if (fun == null) {
            return false;
        }

        long oldSize = size.ToLong();

        ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
        LLNode<Data> prev = null;

        while (itr.IsValid()) {
            Box<LLNode<Data>> box = itr.GetCurrent();
            LLNode<Data> node = box.Get();

            if (fun.Apply(node.Get())) {
                prev = node;
                itr.Next();
            } else {
                box.Set(node.GetNext().Get());
                if (tailref.Get() == node) {
                    tailref.Set(prev);
                }
                size.Decrement();
            }
        }
        if (oldSize != size.ToLong()) {
            return true;
        } else
            return false;
    }
}
