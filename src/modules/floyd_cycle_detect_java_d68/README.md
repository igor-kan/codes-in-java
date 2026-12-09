# Floyd Tortoise-Hare Functional Cycle Analyzer (`floyd_cycle_detect_java_d68`)

> Category: **Graph Algorithms** | Language: **Java 21**

## Overview

Detects the cycle of a functional graph by advancing a slow pointer one link per step and a fast pointer two links per step until they meet, then measures the tail length and the cycle length by re-walking from the origin and around the loop.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(mu + lambda) pointer advances with constant-state scanning` |
| **Space Complexity** | `O(1) auxiliary pointer storage` |

## Mathematical & Safety Invariants

- The reported cycle start lies on the eventual cycle of the functional graph.
- Every pointer advance stays inside the valid index range of the mapping.
- The tail length plus the cycle length never exceeds the number of nodes.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.floyd_cycle_detect_java_d68.UnitTests
```

---
© 2026 Igor Kan
