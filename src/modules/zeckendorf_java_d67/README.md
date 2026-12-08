# Zeckendorf Greedy Fibonacci Numeral Engine (`zeckendorf_java_d67`)

> Category: **Combinatorics** | Language: **Java 21**

## Overview

Builds the ascending Fibonacci table and represents every non-negative integer as a sum of pairwise non-consecutive Fibonacci numbers by subtracting the largest usable term at each step, exposing the ascending index vector and the reconstructed total.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log n) Fibonacci table construction plus one greedy scan per query` |
| **Space Complexity** | `O(log n) Fibonacci values and digit buffer` |

## Mathematical & Safety Invariants

- The chosen Fibonacci indices are pairwise non-consecutive.
- The sum of the chosen Fibonacci values recovers the input integer exactly.
- The representation of zero is the empty index vector with total zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.zeckendorf_java_d67.UnitTests
```

---
© 2026 Igor Kan
