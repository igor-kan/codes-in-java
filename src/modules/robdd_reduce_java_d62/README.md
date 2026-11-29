# Reduced Ordered Binary Decision Diagram with Apply Cache (`robdd_reduce_java_d62`)

> Category: **Boolean Decision Diagrams** | Language: **Java 21**

## Overview

Builds reduced ordered binary decision diagrams for Boolean functions over a fixed variable order, combining diagrams with memoized apply operations, structural reduction, and exact model counting.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(|A| * |B|) apply over node sets, O(nodes) satisfying-count recursion` |
| **Space Complexity** | `O(nodes) unique and memo tables` |

## Mathematical & Safety Invariants

- Shannon expansion nodes are unique for each variable, low, and high triple.
- Nodes with identical low and high children are eliminated during construction.
- The satisfying count matches brute-force enumeration of all assignments.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.robdd_reduce_java_d62.UnitTests
```

---
© 2026 Igor Kan
