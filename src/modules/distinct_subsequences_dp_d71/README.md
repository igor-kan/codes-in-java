# Distinct Subsequences Count with Last-Occurrence Table (`distinct_subsequences_dp_d71`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Counts all distinct subsequences (including the empty subsequence) of an ASCII string using the recurrence total(i) = 2*total(i-1) - total(previous_same - 1), saturating at 2^60 to stay overflow-safe.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) single pass with last-occurrence subtraction` |
| **Space Complexity** | `O(n) prefix-count table and O(1) last-occurrence table` |

## Mathematical & Safety Invariants

- The empty string has exactly one distinct subsequence.
- Every non-empty string has at least two distinct subsequences (empty and itself).
- A string of n repetitions of one character has exactly n + 1 distinct subsequences.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.distinct_subsequences_dp_d71.UnitTests
```

---
© 2026 Igor Kan
