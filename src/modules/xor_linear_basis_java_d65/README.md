# GF(2) Linear Basis Subset-XOR Summarizer (`xor_linear_basis_java_d65`)

> Category: **Linear Algebra** | Language: **Java 21**

## Overview

Builds a 64-bit linear basis over GF(2) by inserting each value from the most significant bit downward, then reports the rank of the span and the maximum subset XOR via greedy basis reduction.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(64 * N) Gaussian elimination over 64-bit basis vectors plus O(64) greedy maximization` |
| **Space Complexity** | `O(64) basis array` |

## Mathematical & Safety Invariants

- The maximum subset XOR is the largest value reachable by XORing any subset.
- The number of distinct subset XOR values equals two raised to the reported rank.
- Zero vectors never increase the rank and never change the maximum subset XOR.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.xor_linear_basis_java_d65.UnitTests
```

---
© 2026 Igor Kan
