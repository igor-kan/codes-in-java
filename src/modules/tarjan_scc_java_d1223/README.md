# Tarjan Single-Pass Strongly Connected Components Solver (`tarjan_scc_java_d1223`)

> Category: **Graph Algorithms** | Language: **Java 21**

## Overview

Groups directed graph vertices into strongly connected components using discovery timestamps and active stack low-link values.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V + E) low-link DFS stack condensation` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Mutually reachable vertices share one identical component ID.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.tarjan_scc_java_d1223.UnitTests
```

---
© 2026 Igor Kan
