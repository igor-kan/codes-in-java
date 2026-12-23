# Space-Compressed 0/1 Knapsack Value Optimizer (`knapsack_01_java_d1223`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Solves binary 0/1 knapsack maximization in O(W) memory by iterating capacities descending to enforce at-most-once item inclusion.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N * W) reverse-capacity 1D transition` |
| **Space Complexity** | `O(W)` |

## Mathematical & Safety Invariants

- Matches exact optimal value under strict weight capacity bound.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.knapsack_01_java_d1223.UnitTests
```

---
© 2026 Igor Kan
