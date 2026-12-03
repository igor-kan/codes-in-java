# Gusfield Gomory-Hu Cut Tree Constructor (`gomory_hu_cut_tree_java_d65`)

> Category: **Network Flow** | Language: **Java 21**

## Overview

Builds a Gomory-Hu cut tree with Gusfield's simplified parent-rewiring algorithm, computing each pairwise edge capacity with an undirected Dinic maximum-flow routine and identifying the source-side reachable set from the residual graph.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) Dinic max-flow calls on undirected capacities with O(V^2 E) block-flow work` |
| **Space Complexity** | `O(N^2) stored cut-tree plus per-flow residual graph` |

## Mathematical & Safety Invariants

- The minimum edge on the cut-tree path between any two vertices equals their minimum separating cut capacity.
- A cut tree on N vertices contains exactly N minus one parent-derived edges plus a self-parent at the root.
- A single-vertex graph produces a trivial tree without running any flow.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.gomory_hu_cut_tree_java_d65.UnitTests
```

---
© 2026 Igor Kan
