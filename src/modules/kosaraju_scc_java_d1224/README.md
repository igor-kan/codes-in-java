# Kosaraju Two-Pass DFS Strongly Connected Components Solver (`kosaraju_scc_java_d1224`)

> Category: **Graph Algorithms** | Language: **Java 21**

## Overview

Computes strongly connected component count using forward post-order stack and transposed graph DFS.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V + E) finish-order + transpose graph DFS` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Mutually reachable vertices map to one identical component ID.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.kosaraju_scc_java_d1224.UnitTests
```

---
© 2026 Igor Kan
