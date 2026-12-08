# Stirling Number and Bell Number Engine (`stirling_bell_java_d66`)

> Category: **Combinatorics** | Language: **Java 21**

## Overview

Computes Stirling numbers of the second kind by subset-partition recurrence, unsigned Stirling numbers of the first kind by cycle recurrence, and Bell numbers as row sums, exposing both point queries and triangular tables.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n * k) rolling-row recurrences for both Stirling kinds and O(n^2) Bell accumulation` |
| **Space Complexity** | `O(k) rolling rows plus O(n^2) triangle storage when requested` |

## Mathematical & Safety Invariants

- The second-kind number S(n,k) counts partitions of an n-element set into k nonempty unlabeled blocks.
- The unsigned first-kind number c(n,k) counts permutations of n elements with exactly k cycles and its row sum equals n factorial.
- The Bell number B(n) equals the sum over k of S(n,k) and satisfies the binomial convolution recurrence.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.stirling_bell_java_d66.UnitTests
```

---
© 2026 Igor Kan
