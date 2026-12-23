# O(N log N) Patience-Sorting Strictly Increasing Subsequence (`lis_patience_java_d1223`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Maintains smallest possible ending values for increasing subsequences of every length via binary search.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) lower-bound tail binary search` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- LIS length of strictly reversed sequence is 1 and sorted unique sequence is N.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.lis_patience_java_d1223.UnitTests
```

---
© 2026 Igor Kan
