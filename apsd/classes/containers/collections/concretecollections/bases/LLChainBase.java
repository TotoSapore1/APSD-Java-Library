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
    protected class ListBRefIterator implements BackwardIterator<Box<LLNode<Data>>> { // TODO

        protected long curr = -1L;
        protected Vector<Box<LLNode<Data>>> vec = null;

        public ListBRefIterator() {
            Reset();
        }

        public ListBRefIterator(ListBRefIterator ref) {
            curr = ref.curr;
            vec = new Vector<>(ref.vec);
        }

        @Override
        public boolean IsValid() {
            if (curr < 0 && curr >= Size().ToLong()) {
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

    /* ************************************************************************ */
    /* Override specific member functions from IterableContainer */
    /* ************************************************************************ */

    // ListFIterator
    // FIterator
    // ListBIterator
    // BIterator

    /* ************************************************************************ */
    /* Override specific member functions from Sequence */
    /* ************************************************************************ */

    // GetFirst
    // GetLast
    // SubSequence

    /* ************************************************************************ */
    /* Override specific member functions from RemovableAtSequence */
    /* ************************************************************************ */

    // AtNRemove
    // FirstNRemove
    // LastNRemove

    /* ************************************************************************ */
    /* Override specific member functions from Collection */
    /* ************************************************************************ */

    // Filter

}
