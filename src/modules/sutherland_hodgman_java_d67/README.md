# Sutherland-Hodgman Convex Rectangle Polygon Clipper (`sutherland_hodgman_java_d67`)

> Category: **Computational Geometry** | Language: **Java 21**

## Overview

Clips an arbitrary polygon against an axis-aligned rectangle through four successive Sutherland-Hodgman half-plane passes, preserving vertex order, inserting boundary intersections on every crossing, and dropping the polygon whenever a pass leaves no vertices.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V) four half-plane passes over the polygon vertices` |
| **Space Complexity** | `O(V) intermediate ordered vertex buffers` |

## Mathematical & Safety Invariants

- Every returned vertex lies inside the closed axis-aligned clipping rectangle.
- Clipping a polygon that already fits inside the rectangle preserves its vertices and order.
- The clipped polygon area is never larger than the original polygon area.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.sutherland_hodgman_java_d67.UnitTests
```

---
© 2026 Igor Kan
