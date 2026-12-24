# Unbounded Minimum-Coin Dynamic Programming Optimizer (`coin_change_java_d1224`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes the minimum number of coins summing exactly to target amount returning -1 when impossible.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(A * C) bottom-up unbounded transition` |
| **Space Complexity** | `O(A)` |

## Mathematical & Safety Invariants

- Returns 0 for amount 0 and -1 for infeasible targets.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.coin_change_java_d1224.UnitTests
```

---
© 2026 Igor Kan
