# Algorithm R Reservoir Sampling Index Selector (`reservoir_sampling_java_d64`)

> Category: **Randomized Algorithms** | Language: **Java 21**

## Overview

Selects a uniform random sample of k stream positions from a stream of n positions with Algorithm R, filling the reservoir and replacing a random slot whenever the running position draws a slot index.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) single pass with O(k) reservoir slots and constant extra state` |
| **Space Complexity** | `O(k) reservoir array` |

## Mathematical & Safety Invariants

- The returned sample size is the minimum of k and the stream size.
- Returned positions are distinct and lie inside the stream index range.
- When k exceeds the stream size every position is returned.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.reservoir_sampling_java_d64.UnitTests
```

---
© 2026 Igor Kan
