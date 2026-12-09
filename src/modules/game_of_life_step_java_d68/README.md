# Conway Game of Life Step Automaton (`game_of_life_step_java_d68`)

> Category: **Cellular Automata** | Language: **Java 21**

## Overview

Advances a finite Game of Life board by one generation, counting the eight Moore neighbors of every cell and applying the birth-survival rule that keeps cells with two or three live neighbors and revives empty cells with exactly three.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(rows * cols) single synchronized neighbor-count pass` |
| **Space Complexity** | `O(rows * cols) next-generation buffer` |

## Mathematical & Safety Invariants

- The next board has exactly the same row and column dimensions as the input board.
- A two-by-two block of live cells is a fixed point of the transition.
- A horizontal blinker on the middle row becomes vertical after one step and returns after the second.

## Module Architecture

| File | Lifecycle Role |
| :--- | :--- |
| `Types.java` | Stage 01 |
| `Errors.java` | Stage 02 |
| `Contract.java` | Stage 03 |
| `Core.java` | Stage 04 |
| `Validation.java` | Stage 05 |
| `FastPath.java` | Stage 06 |
| `Concurrent.java` | Stage 07 |
| `Invariants.java` | Stage 08 |
| `UnitTests.java` | Stage 09 |
| `PropertyTests.java` | Stage 10 |
| `Benchmark.java` | Stage 11 |
| `README.md` | Stage 12 |

## Verification & Execution Example

```text
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.game_of_life_step_java_d68.UnitTests
```

---
© 2026 Igor Kan
