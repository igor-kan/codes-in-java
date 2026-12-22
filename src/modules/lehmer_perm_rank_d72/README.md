# Lehmer Code Permutation Rank and Unrank (`lehmer_perm_rank_d72`)

> Category: **Combinatorics** | Language: **Java 21**

## Overview

Encodes and decodes permutations of 1..n in lexicographic order using the Lehmer code and factoradic place values, selecting the next remaining value with Fenwick-tree binary lifting.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n log n) Fenwick-tree order statistics for rank and unrank` |
| **Space Complexity** | `O(n) Fenwick tree, factorial table, and output array` |

## Mathematical & Safety Invariants

- Rank of the identity permutation 1..n is zero.
- Rank of the reversed permutation n..1 is n! - 1.
- Unranking a permutation and ranking it again yields the original rank for all ranks in [0, n!).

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.lehmer_perm_rank_d72.UnitTests
```

---
© 2026 Igor Kan
