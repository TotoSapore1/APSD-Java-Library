package apsd.interfaces.containers.base;
import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Reallocable;

/** Interface: ClearableContainer che è anche Reallocable. */
public interface ReallocableContainer<T extends ReallocableContainer<T>> extends ClearableContainer<T>, Reallocable {
  // Must extend ClearableContainer and Reallocable.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of ReallocableContainer                        */
  /* ************************************************************************ */

  double GROW_FACTOR = 2.0; // Must be strictly greater than 1.
  double SHRINK_FACTOR = 2.0; // Must be strictly greater than 1.

  // Capacity
  abstract Natural Capacity();

  // Grow
  default void Grow(Natural dim){
    this.Realloc(Natural.Of((long) (dim.ToLong() + (GROW_FACTOR * Capacity().ToLong()))));
  }

  // Grow
  default void Grow(){
    this.Realloc(Natural.Of((long) (Natural.ONE.ToLong() + (GROW_FACTOR * Capacity().ToLong()))));
  }

  // Shrink
  default void Shrink(){
    this.Realloc(Natural.Of((long) (Capacity().ToLong() / SHRINK_FACTOR)));
  }


  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size

  @Override
  default Natural Size(){
    if (Capacity().IsZero()){
      return Natural.ZERO;
    }
    else return Size();
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  default void Clear(){
    // Clear(); TODO
  }

}
