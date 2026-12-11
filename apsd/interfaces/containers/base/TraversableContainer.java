package apsd.interfaces.containers.base;

import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Accumulator;
import apsd.interfaces.traits.Predicate;

/**
 * Interface: MembershipContainer con supporto all'attraversamento.
 */
public interface TraversableContainer<T extends TraversableContainer<T, Data>, Data>
        extends MembershipContainer<T, Data> {
    // Must extend MembershipContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of TraversableContainer */
    /* ************************************************************************ */

    // TraverseForward
    abstract boolean TraverseForward(Predicate<Data> pred);

    // TraverseBackward
    abstract boolean TraverseBackward(Predicate<Data> pred);

    // FoldForward
    default <Acc> Acc FoldForward(Accumulator<Data, Acc> fun, Acc ini) {
        final Box<Acc> acc = new Box<>(ini);
        if (fun != null)
            TraverseForward(dat -> {
                acc.Set(fun.Apply(dat, acc.Get()));
                return false;
            });
        return acc.Get();
    }

    // FoldBackward
    default <Acc> Acc FoldBackward(Accumulator<Data, Acc> fun, Acc ini) {
        final Box<Acc> acc = new Box<>(ini);
        if (fun != null)
            TraverseBackward(dat -> {
                acc.Set(fun.Apply(dat, acc.Get()));
                return false;
            });
        return acc.Get();
    }

    // Multiplicity
    default Natural Multiplicity(Data dat) {
        return FoldForward((curr, cnt) -> {
            if ((curr == null && dat == null) || (curr != null && curr.equals(dat))) {
                return cnt.Increment();
            }
            return cnt;
        }, Natural.ZERO);
    }

    // IsEqual
    default boolean IsEqual(TraversableContainer<?, Data> con) {
        if ((con == null) || (!this.Size().equals(con.Size()))) {
            return false;
        }
        if (this == con) {
            return true;
        }
        return !TraverseForward(dat -> {
            return (Multiplicity(dat).compareTo(con.Multiplicity(dat)) != 0);
        });
    }

    /* ************************************************************************ */
    /* Override specific member functions from Container */
    /* ************************************************************************ */

    // Size
    @Override
    default Natural Size() {
        final MutableNatural size = MutableNatural.Of(0);
        TraverseForward(dat -> {
            size.Increment();
            return false;
        });
        return Natural.Of(size);
    }

    /* ************************************************************************ */
    /* Override specific member functions from MembershipContainer */
    /* ************************************************************************ */

    // Exists
    default boolean Exists(Data dat) {
        return TraverseForward(num -> {
            if ((dat == null && num == null) || (num != null && num.equals(dat))) {
                return true;
            } else
                return false;
        });
    }

}
