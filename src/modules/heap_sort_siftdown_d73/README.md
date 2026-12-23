# In-Place Max-Heap Sort with Instrumented Sift-Down Counters (`heap_sort_siftdown_d73`)

> Category: **Sorting** | Language: **Java 21**

## Overview

Sorts a copy of the input array by building a max-heap with bottom-up sift-down operations, then repeatedly swapping the heap root with the last active element, shrinking the active range, and restoring the heap property while counting comparisons and swaps.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n log n) heapify plus extraction with sift-down operations` |
| **Space Complexity** | `O(n) copied heap array and constant counter state` |

## Mathematical & Safety Invariants

- The returned array is a nondecreasing permutation of the input values.
- The original input array is never modified.
- For arrays of length at least two the comparator performs a positive number of comparisons and swaps.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.heap_sort_siftdown_d73.UnitTests
```

---
© 2026 Igor Kan
