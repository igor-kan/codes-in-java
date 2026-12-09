# Two-Pointer Trapping Rain Water Volume Engine (`trapping_rain_java_d68`)

> Category: **Arrays** | Language: **Java 21**

## Overview

Measures the water that can be trapped between vertical bars of varying height using two pointers that advance inward while maintaining the best left and right wall heights, adding the deficit above every shorter column.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) converging two-pointer scan with running boundary maxima` |
| **Space Complexity** | `O(1) auxiliary scalars` |

## Mathematical & Safety Invariants

- No water is trapped by a strictly monotone skyline.
- Every added unit is bounded by the smaller of the two running wall maxima.
- The reported column count equals the length of the input array.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.trapping_rain_java_d68.UnitTests
```

---
© 2026 Igor Kan
