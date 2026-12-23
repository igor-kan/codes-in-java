# Kruskal MST Solver with Path-Compressed Union-by-Rank DSU (`kruskal_dsu_java_d1223`)

> Category: **Minimum Spanning Trees** | Language: **Java 21**

## Overview

Sorts undirected edges by ascending weight and greedily merges distinct components using union-by-rank path compression.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(E log E) edge sort + O(E alpha(V)) disjoint-set merges` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Cycles are skipped safely and resulting forest has V - 1 edges on connected graphs.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.kruskal_dsu_java_d1223.UnitTests
```

---
© 2026 Igor Kan
