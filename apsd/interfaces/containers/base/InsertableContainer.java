package apsd.interfaces.containers.base;

/** Interface: Container con supporto all'inserimento di un dato. */
public interface InsertableContainer<T extends InsertableContainer<T, Data>, Data> extends Container<T> {
  // Must extend Container.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of InsertableContainer                         */
  /* ************************************************************************ */

  // Insert
    abstract boolean Insert(Data Data);

  // AllInserted

  // SomeInserted

}
