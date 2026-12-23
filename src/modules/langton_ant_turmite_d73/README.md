# Sparse Hash-Grid Langton's Ant Turmite Simulation (`langton_ant_turmite_d73`)

> Category: **Cellular Automata** | Language: **Java 21**

## Overview

Simulates Langton's ant on an unbounded sparse integer grid by storing black cells in a hash set keyed by packed 64-bit coordinates: on a white cell the ant turns right and paints black, while on a black cell it turns left and erases to white before stepping forward.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(steps) expected hash-set cell flips and moves` |
| **Space Complexity** | `O(distinct visited black cells) sparse coordinate storage` |

## Mathematical & Safety Invariants

- The number of black cells never exceeds the number of executed steps.
- The parity of the black cell count matches the parity of the executed step count.
- The returned black cell array is sorted ascending with unique packed cell keys.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.langton_ant_turmite_d73.UnitTests
```

---
© 2026 Igor Kan
