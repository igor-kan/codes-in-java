# Mo Block-Ordered Offline Distinct Counter (`mo_offline_distinct_java_d65`)

> Category: **Range Query Structures** | Language: **Java 21**

## Overview

Answers offline distinct-value range queries with Mo's algorithm, sorting queries by block of the left endpoint and alternating right-endpoint direction by block parity while maintaining a frequency map under incremental endpoint moves.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O((N + Q) sqrt N) pointer movement after block-and-parity query ordering` |
| **Space Complexity** | `O(N + Q + U) value frequency map and ordered query buffer` |

## Mathematical & Safety Invariants

- Every reported distinct count equals the number of unique values in its inclusive query range.
- The answer order matches the original query order even though processing order is reordered.
- An empty query set produces an empty result array.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.mo_offline_distinct_java_d65.UnitTests
```

---
© 2026 Igor Kan
