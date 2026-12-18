# DSATUR Saturation-Degree Graph Coloring Heuristic (`dsatur_graph_color_d71`)

> Category: **Graph Coloring** | Language: **Java 21**

## Overview

Orders vertices dynamically by DSATUR: at each step it colors the uncolored vertex with the largest number of distinct colored neighbors, breaking ties by larger degree, and assigns it the smallest color absent from its neighbors.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V^2 + V*E) saturation scans and smallest-available color selection` |
| **Space Complexity** | `O(V + E) adjacency, color, and timestamp arrays` |

## Mathematical & Safety Invariants

- No edge connects two vertices that received the same color.
- An edgeless non-empty graph receives exactly one color.
- The number of colors never exceeds the vertex count.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.dsatur_graph_color_d71.UnitTests
```

---
© 2026 Igor Kan
