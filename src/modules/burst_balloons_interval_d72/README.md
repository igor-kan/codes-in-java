# Burst Balloons Interval Dynamic Programming (`burst_balloons_interval_d72`)

> Category: **Interval Dynamic Programming** | Language: **Java 21**

## Overview

Computes the maximum coins obtainable by bursting all balloons where bursting balloon i earns left * i * right from its current neighbors. Pads the array with virtual 1-valued boundary balloons and evaluates every interval by choosing the last balloon burst inside it.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^3) interval length loop with last-burst split` |
| **Space Complexity** | `O(n^2) padded value and DP table` |

## Mathematical & Safety Invariants

- An empty balloons array yields zero coins.
- Every result for non-negative balloon values is non-negative and at least the maximum single-balloon product.
- The padded boundary balloons are never burst and always contribute a factor of one.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.burst_balloons_interval_d72.UnitTests
```

---
© 2026 Igor Kan
