# Critical-Bit Binary Radix Tree with Prefix Enumeration (`critbit_tree_java_d62`)

> Category: **String Indexes** | Language: **Java 21**

## Overview

Maintains a crit-bit tree over byte-string keys in an arena of nodes, branching only on the first discriminating bit of each key pair and enumerating every stored key that starts with a queried prefix.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(k) insert and lookup over k key bits, O(m + k) prefix enumeration` |
| **Space Complexity** | `O(total key bytes)` |

## Mathematical & Safety Invariants

- Every internal node stores the one bit position where its two subtrees diverge.
- All keys reported for a prefix share that prefix and are returned in ascending order.
- Inserting an existing key updates its value without changing the tree size.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.critbit_tree_java_d62.UnitTests
```

---
© 2026 Igor Kan
