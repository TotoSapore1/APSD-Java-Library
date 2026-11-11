package apsd.interfaces.containers.base;
import apsd.classes.utilities.Natural;

/** Interface: ReallocableContainer che è espandibile e riducibile. */
public interface ResizableContainer<T extends ResizableContainer<T>> extends ReallocableContainer<T> {
  // T must have a recursive bound.
  // Must extend ReallocableContainer.

  /* ************************************************************************ */
  /* Specific member functions of ResizableContainer                          */
  /* ************************************************************************ */

  double THRESHOLD_FACTOR = 2.0; // Must be strictly greater than 1.

  // Expand
  abstract void Expand(Natural dim);

  default void Expand(){
    Expand(Natural.ONE);
  }

  // Reduce
  abstract void Reduce(Natural dim);

  default void Reduce(){
    Reduce(Natural.ONE);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  abstract Natural Size();

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

  // Grow
  @Override
  default void Grow(Natural dim){
    if (dim == null) {throw new NullPointerException("Il Natural non puó essere Null");}
    if (this.Size().ToLong() + dim.ToLong() >= this.Capacity().ToLong()){
      ReallocableContainer.super.Grow(dim);
    }
  }

  // Shrink
  @Override
  default void Shrink(){
    if (((long) (SHRINK_FACTOR * this.Size().ToLong() * THRESHOLD_FACTOR)) <= this.Capacity().ToLong()) {
      ReallocableContainer.super.Shrink();
    }
  }

}
