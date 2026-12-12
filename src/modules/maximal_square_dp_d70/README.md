# Maximal All-Ones Square Dynamic Program (`maximal_square_dp_d70`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Finds the side length of the largest axis-aligned square of ones inside a binary grid by combining the top, left, and top-left neighbouring square sizes into a rolling one-dimensional table.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(rows * cols) rolling-row recurrence over the binary grid` |
| **Space Complexity** | `O(cols) rolling state rows` |

## Mathematical & Safety Invariants

- The reported area always equals the reported side squared.
- The reported side never exceeds the smaller grid dimension.
- A grid with no ones reports a zero side and zero area.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.maximal_square_dp_d70.UnitTests
```

---
© 2026 Igor Kan
