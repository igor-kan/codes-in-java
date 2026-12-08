# Degree-Oriented Triangle Counting Engine (`triangle_count_java_d67`)

> Category: **Graph Algorithms** | Language: **Java 21**

## Overview

Counts every triangle of an undirected simple graph by orienting each edge from the lower-degree endpoint to the higher-degree endpoint, intersecting forward adjacency sets so each triangle is discovered exactly once, and reporting both the total and the per-vertex incidence counts.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(sum over oriented edges of out-degree products) after degree ordering` |
| **Space Complexity** | `O(V + E) deduplicated adjacency plus O(V) incidence counters` |

## Mathematical & Safety Invariants

- Every triangle of the graph is counted exactly once by the degree orientation.
- The total triangle count equals one third of the sum of per-vertex incidence counts.
- Duplicate edges and self loops never change the triangle count.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.triangle_count_java_d67.UnitTests
```

---
© 2026 Igor Kan
