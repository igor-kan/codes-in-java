# Axis-Aligned Rectangle Union Area Sweep (`rectangle_union_area_java_d64`)

> Category: **Computational Geometry** | Language: **Java 21**

## Overview

Computes the total area covered by a set of axis-aligned rectangles by sweeping sorted x-events over coordinate-compressed y segments, accumulating covered length times horizontal distance between consecutive event coordinates.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) after O(n log n) event sorting with coordinate-compressed y coverage` |
| **Space Complexity** | `O(n) compressed coordinates and per-segment coverage counts` |

## Mathematical & Safety Invariants

- The union area of disjoint rectangles equals the sum of their areas.
- Overlapping rectangles are counted once in the covered region.
- The reported rectangle count equals the input list size.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.rectangle_union_area_java_d64.UnitTests
```

---
© 2026 Igor Kan
