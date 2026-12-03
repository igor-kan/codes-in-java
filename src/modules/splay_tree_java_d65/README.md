# Top-Down Splay Ordered Set with Rank Selection (`splay_tree_java_d65`)

> Category: **Data Structures** | Language: **Java 21**

## Overview

Implements a self-adjusting splay tree ordered long set with deterministic top-down splaying, duplicate rejection, size-maintained subtree counts, deletion by splicing the maximum of the left subtree, and rank-order selection.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log N) amortized insert, membership, deletion, and rank selection through splaying` |
| **Space Complexity** | `O(N) linked nodes with subtree sizes` |

## Mathematical & Safety Invariants

- The stored size never counts a duplicated key twice.
- After every mutation an in-order traversal yields strictly ascending keys.
- Rank selection returns the key at the requested one-based position when the rank is valid.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.splay_tree_java_d65.UnitTests
```

---
© 2026 Igor Kan
