# Tree Maximum-Weight Independent Set Dynamic Program (`tree_mwis_dp_d71`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes a maximum-total-weight independent vertex set of a weighted tree by rooting it and evaluating include and exclude DP states in reverse traversal order, then reconstructing the chosen vertices.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) iterative traversal with constant-work include/exclude merges` |
| **Space Complexity** | `O(n) adjacency, parent, order, and DP arrays` |

## Mathematical & Safety Invariants

- Selected vertices never share an edge.
- The reported weight equals the sum of weights of the selected vertices.
- A tree with all negative vertex weights reports an empty selection with zero weight.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.tree_mwis_dp_d71.UnitTests
```

---
© 2026 Igor Kan
