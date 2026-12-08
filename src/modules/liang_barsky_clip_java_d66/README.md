# Liang-Barsky Parametric Line Clipper (`liang_barsky_clip_java_d66`)

> Category: **Computational Geometry** | Language: **Java 21**

## Overview

Clips a line segment against an axis-aligned rectangle by intersecting the segment parameter interval with four half-plane constraints, returning the trimmed endpoints or reporting that the segment misses the rectangle entirely.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) four half-plane parametric interval intersections per segment` |
| **Space Complexity** | `O(1) scalar state for the clip parameters` |

## Mathematical & Safety Invariants

- Every returned endpoint lies inside the closed clipping rectangle.
- The returned endpoints remain collinear with the input segment and preserve its direction.
- The clipper reports a miss exactly when the segment parameter interval has no intersection with the rectangle.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.liang_barsky_clip_java_d66.UnitTests
```

---
© 2026 Igor Kan
