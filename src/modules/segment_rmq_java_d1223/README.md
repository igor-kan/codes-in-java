# Iterative ZKW Bottom-Up Segment Tree Range-Minimum Query (`segment_rmq_java_d1223`)

> Category: **Segment Trees** | Language: **Java 21**

## Overview

Eliminates recursion overhead using a flat 2*N power-of-two array for fast point replacements and associative range minimum queries.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log N) iterative point set and half-open [l, r) RMQ` |
| **Space Complexity** | `O(2 * N)` |

## Mathematical & Safety Invariants

- Queries match linear minimum scan across arbitrary half-open intervals.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.segment_rmq_java_d1223.UnitTests
```

---
© 2026 Igor Kan
