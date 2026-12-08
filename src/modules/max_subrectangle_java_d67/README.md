# Maximum Sum Subrectangle 2D Kadane Engine (`max_subrectangle_java_d67`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Finds the maximum total over every axis-aligned subrectangle of an integer matrix by compressing each pair of row boundaries into a one-dimensional column sum and running Kadane's linear scan to recover the best row band and column interval.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(rows^2 * cols) row-band compression with a linear Kadane column scan` |
| **Space Complexity** | `O(cols) compressed column accumulation buffer` |

## Mathematical & Safety Invariants

- The reported sum equals the total of the returned rectangle.
- The returned rectangle is non-empty and lies inside the matrix bounds.
- No alternative axis-aligned subrectangle has a strictly larger total.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.max_subrectangle_java_d67.UnitTests
```

---
© 2026 Igor Kan
