# Knuth-Yao Optimal Binary Search Tree Cost Solver (`optimal_bst_java_d63`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes the minimum weighted successful-search cost of a binary search tree by interval dynamic programming and restricts each root search to the monotone Knuth-Yao bounds.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) interval DP with monotone root bounds` |
| **Space Complexity** | `O(n^2) cost and root tables` |

## Mathematical & Safety Invariants

- The reported cost equals the unrestricted cubic dynamic-programming optimum.
- The chosen root lies inside the interval and its monotone search range.
- Zero frequencies yield zero cost and an empty tree reports root zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.optimal_bst_java_d63.UnitTests
```

---
© 2026 Igor Kan
