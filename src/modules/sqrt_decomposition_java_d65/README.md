# Block-Sqrt Range Add and Range Sum Array (`sqrt_decomposition_java_d65`)

> Category: **Range Query Structures** | Language: **Java 21**

## Overview

Maintains a long array under range additions and range sums with square-root block decomposition, handling partial boundary blocks elementwise and whole interior blocks through per-block lazy increments.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(sqrt N) per range update or range sum with two partial blocks and whole-block lazy tags` |
| **Space Complexity** | `O(N) backing values plus O(N / B) block sums and lazy tags` |

## Mathematical & Safety Invariants

- Every range sum equals the sum of the current logical element values.
- A whole-block addition shifts exactly the elements of that block by the given delta.
- Single-element ranges and ranges ending on the final block both remain correct.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.sqrt_decomposition_java_d65.UnitTests
```

---
© 2026 Igor Kan
