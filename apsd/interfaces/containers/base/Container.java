package apsd.interfaces.containers.base;
import apsd.classes.utilities.Natural;

/** Interface: Container, la base di tutti i contenitori. */
public interface Container<T extends Container<T> > {
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Container                                   */
  /* ************************************************************************ */

  // Empty
    abstract T Empty();

  // Size
    abstract Natural Size();

  // IsEmpty
    default boolean IsEmpty(){
        if (this.Size() == Natural.ZERO){
            return true;
        }
        else return false;
    }
}
