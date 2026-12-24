# Space-Rolling Levenshtein Edit Distance Solver (`edit_dist_java_d1224`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes exact single-character insert/delete/substitute Levenshtein distance in linear auxiliary memory.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N * M) time and O(M) rolling row` |
| **Space Complexity** | `O(M)` |

## Mathematical & Safety Invariants

- Satisfies symmetry dist(a, b) == dist(b, a) and identity dist(a, a) == 0.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.edit_dist_java_d1224.UnitTests
```

---
© 2026 Igor Kan
