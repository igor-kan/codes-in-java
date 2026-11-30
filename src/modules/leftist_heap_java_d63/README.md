# Rank-Balanced Leftist Mergeable Minimum Heap (`leftist_heap_java_d63`)

> Category: **Priority Queues** | Language: **Java 21**

## Overview

Maintains a mergeable minimum heap where every node stores its null-path-length rank, merges recurse along the shorter right spine, and child swaps preserve the leftist invariant.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log n) amortized insert and pop, O(log n) merge on right spines` |
| **Space Complexity** | `O(n) nodes with rank metadata` |

## Mathematical & Safety Invariants

- Repeated popMin emits values in non-decreasing order.
- The rank of every node equals one plus the rank of its right child.
- The stored size matches the number of inserted minus removed elements.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.leftist_heap_java_d63.UnitTests
```

---
© 2026 Igor Kan
