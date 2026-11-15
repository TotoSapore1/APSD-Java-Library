package apsd.interfaces.containers.deqs;

import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;

public interface Stack<T extends Stack<T, Data>, Data> extends ClearableContainer<T>, InsertableContainer<T, Data> {
    // Must extend ClearableContainer and InsertableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Stack                                       */
    /* ************************************************************************ */

    // Top
    abstract Data Top();

    // Pop
    abstract void Pop();

    // TopNPop
    default Data TopNPop() {
        Data dat = this.Top();
        this.Pop();
        return dat;
    }

    // SwapTop
    default void SwapTop(Data dat) {
        this.Pop();
        this.Push(dat);
    }

    // TopNSwap
    default Data TopNSwap(Data newdat) {
        Data dat = this.TopNPop();
        this.Push(newdat);
        return dat;
    }

    // Push
    abstract void Push(Data dat);

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer               */
    /* ************************************************************************ */

    // Clear
    @Override
    default void Clear() {
        while (!this.IsEmpty()) {
            this.Pop();
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from InsertableContainer              */
    /* ************************************************************************ */

    // Insert
    @Override
    default boolean Insert(Data dat) {
        if (dat == null) {
            return false;
        } else this.Push(dat);
        return true;
    }
}
