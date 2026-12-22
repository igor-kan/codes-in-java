# Running Median with Dual Heaps (`running_median_two_heaps_d72`)

> Category: **Priority Queues** | Language: **Java 21**

## Overview

Maintains a max-heap of the lower half and a min-heap of the upper half of the prefix stream, rebalancing sizes so the lower heap has the same count as or one more element than the upper heap, yielding each prefix median in constant time.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n log n) dual-heap insertion and O(1) median read per element` |
| **Space Complexity** | `O(n) heap storage and output median array` |

## Mathematical & Safety Invariants

- Every emitted median lies between the minimum and maximum values seen so far.
- For an odd-length prefix the median equals the middle order statistic; for an even-length prefix it equals the average of the two middle order statistics.
- The number of emitted medians equals the number of input values.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.running_median_two_heaps_d72.UnitTests
```

---
© 2026 Igor Kan
