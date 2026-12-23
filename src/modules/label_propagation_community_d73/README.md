# Deterministic Asynchronous Label Propagation Community Detection (`label_propagation_community_d73`)

> Category: **Graph Clustering** | Language: **Java 21**

## Overview

Detects communities in an undirected graph by asynchronously updating each node label in ascending node order to the most frequent neighboring label, breaking frequency ties by the smallest label, and stopping after a full sweep with no label change or a maximum iteration cap.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(iterations * (V + E + V * distinct-labels)) sequential sweeps` |
| **Space Complexity** | `O(V + E) adjacency lists and label arrays` |

## Mathematical & Safety Invariants

- Every assigned label is a valid original node index in the graph range.
- The reported distinct label count equals the exact number of unique labels in the result.
- On a complete graph all nodes converge to the same shared community label.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.label_propagation_community_d73.UnitTests
```

---
© 2026 Igor Kan
