# Rectangular Spiral Order Matrix Walker (`spiral_matrix_java_d69`)

> Category: **Matrix Traversal** | Language: **Java 21**

## Overview

Walks a rectangular matrix in clockwise spiral order by shrinking the live top, bottom, left, and right boundaries after each edge pass, guarding the final strip so no row or column is emitted twice.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(rows * cols) four-edge peeling of successive rectangular layers` |
| **Space Complexity** | `O(rows * cols) output array` |

## Mathematical & Safety Invariants

- Every input cell appears exactly once in the output.
- The output length equals rows times columns.
- A single row or single column is emitted in its natural order.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.spiral_matrix_java_d69.UnitTests
```

---
© 2026 Igor Kan
