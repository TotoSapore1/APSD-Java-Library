# APSD Java Library

A Java library of classic data structures — vectors, lists, stacks, queues and sets — implemented from scratch, without using `java.util` collections.

Coursework for the *Analysis and Design of Data Structures* (APSD) course. The interface hierarchy and package layout follow the course's UML design; the implementations are my own.

## What's inside

| Family | Implementations |
|---|---|
| Vectors | `Vector`, `CircularVector`, `DynLinearVector`, `DynCircularVector` |
| Lists | `VList` (array-backed), `LLList` (linked) |
| Sorted chains | `VSortedChain`, `LLSortedChain` |
| Stack / Queue | `WStack`, `WQueue` |
| Sets | `WSet`, `WOrderedSet` |

Everything is generic and iterable, with forward/backward iterators in mutable and immutable flavours.

## How it's designed

- **Small interfaces, composed.** Each one declares a single capability — traversable, insertable, removable, iterable — and containers pick the ones they need.
- **Several implementations per structure.** Array-backed for fast indexing, node-based for cheap insertions, circular buffers to avoid shifting elements around.
- **Adapters, not duplicates.** Stacks, queues and sets are built on top of the existing lists and chains, exposing only the operations that make sense for them.
- **Generic throughout.** Containers work with any data type, and ordered variants require it to be comparable.

Sizes and indices use a `Natural` domain type instead of raw integers, so negative values are unrepresentable by construction.

## Build and test

Requires a JDK (17+) and JUnit 5 for the test suite.

```bash
# Linux / macOS
make            # compile
make runtest    # compile + run tests
```

```powershell
# Windows (PowerShell)
.\winbuild.ps1          # compile
.\winbuild.ps1 runtest  # compile + run tests
```

Run either script with no target to list all available targets.
On Windows you may first need: `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned`.

## Credits

- UML diagrams, package structure and class skeletons: Prof. Massimo Benerecetti and Prof. Fabio Mogavero, APSD course.
- `apsd/classes/utilities`, `apsd/interfaces/traits` and the test framework are course-provided.
- References: Cormen et al., *Introduction to Algorithms* (4th ed.); Shaffer, *Data Structures and Algorithm Analysis in Java* (3.2).

Shared as a portfolio piece and study reference.
