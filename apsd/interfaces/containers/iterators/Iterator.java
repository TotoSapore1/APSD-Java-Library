package apsd.interfaces.containers.iterators;

/**
 * Interface: Iteratore arbitrario.
 */
public interface Iterator<Data> {

    /* ************************************************************************ */
    /* Specific member functions of Iterator                                    */
    /* ************************************************************************ */

    // IsValid
    abstract boolean IsValid();

    // Reset
    abstract void Reset();

    // GetCurrent
    abstract Data GetCurrent();
}
