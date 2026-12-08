# Minimum-Raggedness Word Wrap Dynamic Program (`optimal_word_wrap_java_d66`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes an optimal line breaking of a sequence of word lengths for a fixed column width, charging the square of each non-final line's slack and choosing breakpoints that minimise total raggedness while reconstructing the break sequence.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) suffix dynamic program over all feasible line endings` |
| **Space Complexity** | `O(n) cost and successor arrays` |

## Mathematical & Safety Invariants

- Every reconstructed line fits within the column width.
- The reported cost equals the sum of squared slack over all non-final lines.
- No alternative feasible breaking of the same words has strictly lower cost.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.optimal_word_wrap_java_d66.UnitTests
```

---
© 2026 Igor Kan
