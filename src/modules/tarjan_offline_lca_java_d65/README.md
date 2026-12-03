# Tarjan Offline Union-Find Lowest Common Ancestor (`tarjan_offline_lca_java_d65`)

> Category: **Tree Algorithms** | Language: **Java 21**

## Overview

Answers all lowest-common-ancestor queries on a forest offline by running a depth-first traversal, merging finished subtrees into a path-compressed disjoint set, and resolving a query when its later endpoint is visited.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O((N + Q) alpha(N)) depth-first traversal with path-compressed union-find` |
| **Space Complexity** | `O(N + Q) adjacency, query lists, union-find, ancestor, and answer arrays` |

## Mathematical & Safety Invariants

- Every answered pair reports a node that is an ancestor of both endpoints.
- The reported node is the deepest common ancestor of the queried pair.
- Queries whose endpoints lie in different trees remain unanswered.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.tarjan_offline_lca_java_d65.UnitTests
```

---
© 2026 Igor Kan
