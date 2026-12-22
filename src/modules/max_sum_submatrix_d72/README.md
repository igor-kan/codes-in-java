# Maximum Sum Submatrix via Row-Pair Kadane (`max_sum_submatrix_d72`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Finds the non-empty rectangular submatrix with maximum total sum by fixing each pair of top and bottom rows, summing their columns, and running Kadane's algorithm over the compressed one-dimensional array while tracking rectangle boundaries.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(rows^2 * columns) row-pair compression with linear Kadane scan` |
| **Space Complexity** | `O(columns) compressed column sums plus result metadata` |

## Mathematical & Safety Invariants

- The returned rectangle lies inside the matrix bounds and has corners top <= bottom and left <= right.
- The reported sum equals the exact sum of the cells inside the returned rectangle.
- For a matrix with a single cell the result is that cell with its exact coordinates.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.max_sum_submatrix_d72.UnitTests
```

---
© 2026 Igor Kan
