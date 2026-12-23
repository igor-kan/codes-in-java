# Prim Priority-Queue Minimum Spanning Tree Weight Solver (`prim_mst_java_d1223`)

> Category: **Minimum Spanning Trees** | Language: **Java 21**

## Overview

Computes the minimum spanning tree total edge weight of a connected undirected weighted graph via lazy binary-heap expansion.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(E log V) min-heap frontier expansion` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Matches exact MST weight across symmetric edge insertions.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.prim_mst_java_d1223.UnitTests
```

---
© 2026 Igor Kan
