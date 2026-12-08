# ISAP Gap-Relabel Maximum Flow Solver (`isap_max_flow_java_d66`)

> Category: **Network Flow** | Language: **Java 21**

## Overview

Computes maximum s-t flow with the improved shortest augmenting path method, maintaining exact distance-to-sink labels, a gap heuristic that stops relabelling once an empty label class appears, and current-arc pointers that avoid rescanning saturated edges.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V^2 * E) improved shortest augmenting path with distance labels, gap heuristic, and current-arc pointers` |
| **Space Complexity** | `O(V + E) residual adjacency, distance labels, gap counters, and parent arcs` |

## Mathematical & Safety Invariants

- The returned flow equals the capacity of a minimum s-t cut.
- Every augmentation uses only residual edges with positive capacity.
- Flow is zero whenever the sink is unreachable from the source in the residual graph.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.isap_max_flow_java_d66.UnitTests
```

---
© 2026 Igor Kan
