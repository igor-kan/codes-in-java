# In-Place Cycle Sort Permutation Sorter (`cycle_sort_java_d67`)

> Category: **Sorting** | Language: **Java 21**

## Overview

Sorts an array of integers in place by walking each cycle of the permutation that sends every element to its final rank, rotating the cycle members into position so the algorithm performs the theoretically minimal number of writes while tolerating duplicates.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) worst-case rank scan with the minimal number of element writes` |
| **Space Complexity** | `O(1) auxiliary storage` |

## Mathematical & Safety Invariants

- The output array is sorted in non-decreasing order.
- The output is a permutation of the input multiset.
- Already ordered input produces zero writes.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.cycle_sort_java_d67.UnitTests
```

---
© 2026 Igor Kan
