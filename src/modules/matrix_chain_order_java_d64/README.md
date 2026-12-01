# Matrix Chain Order Interval Dynamic Program (`matrix_chain_order_java_d64`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes the minimum scalar multiplication count for a chain of matrices with given dimensions by interval dynamic programming, recording the split index of the optimal root subproblem for reconstruction.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^3) interval dynamic programming with O(n^2) cost and split tables` |
| **Space Complexity** | `O(n^2) cost and split tables` |

## Mathematical & Safety Invariants

- The reported cost is the minimum over every binary parenthesization.
- The recorded root split lies strictly inside the chain interval.
- A single matrix and an empty chain both cost zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.matrix_chain_order_java_d64.UnitTests
```

---
© 2026 Igor Kan
