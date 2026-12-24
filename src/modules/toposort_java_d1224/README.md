# Kahn Lexicographic DAG Topological Sorter (`toposort_java_d1224`)

> Category: **Graph Algorithms** | Language: **Java 21**

## Overview

Produces the lexicographically smallest valid topological execution sequence and returns empty array on cycle.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O((V + E) log V) min-heap zero-indegree release` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Every directed edge points forward in output permutation.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.toposort_java_d1224.UnitTests
```

---
© 2026 Igor Kan
