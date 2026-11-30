# Dancing Links Exact Cover Solver (`dancing_links_exact_cover_java_d63`)

> Category: **Combinatorial Search** | Language: **Java 21**

## Overview

Solves exact cover instances with Knuth's Algorithm X over a dancing-links matrix whose covered columns are unlinked in constant time and restored on backtracking.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `Exponential worst case with O(1) cover/uncover link surgery per node` |
| **Space Complexity** | `O(columns + nodes) circular doubly linked matrices` |

## Mathematical & Safety Invariants

- Every returned row set covers each column exactly once.
- The solver reports null exactly when no exact cover exists.
- Unlinking and relinking a column restore the matrix state on backtracking.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.dancing_links_exact_cover_java_d63.UnitTests
```

---
© 2026 Igor Kan
