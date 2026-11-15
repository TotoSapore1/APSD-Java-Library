package apsd.interfaces.containers.deqs;

import apsd.interfaces.containers.base.ClearableContainer;
import apsd.interfaces.containers.base.InsertableContainer;

public interface Queue<T extends Queue<T, Data>, Data> extends ClearableContainer<T>, InsertableContainer<T, Data> {
    // Must extend ClearableContainer and InsertableContainer.
    // T must have a recursive bound.

    /* ************************************************************************ */
    /* Specific member functions of Queue                                       */
    /* ************************************************************************ */

    // Head
    abstract Data Head();

    // Dequeue
    abstract void Dequeue();

    // HeadNDequeue
    default Data HeadNDequeue(){
        Data dat = this.Head();
        this.Dequeue();
        return dat;
    }

    // Enqueue
    abstract void Enqueue(Data dat);

    /* ************************************************************************ */
    /* Override specific member functions from ClearableContainer               */
    /* ************************************************************************ */

    // Clear
    @Override
    default void Clear(){
        while (!this.IsEmpty()){
            this.Dequeue();
        }
    }

    /* ************************************************************************ */
    /* Override specific member functions from InsertableContainer              */
    /* ************************************************************************ */

    // Insert
    @Override
    default boolean Insert(Data dat){
        if (dat == null){
            return false;
        }
        else this.Enqueue(dat);
        return true;
    }

}
