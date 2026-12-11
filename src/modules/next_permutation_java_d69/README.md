# Lexicographic Next Permutation Stepper (`next_permutation_java_d69`)

> Category: **Combinatorics** | Language: **Java 21**

## Overview

Produces the immediate lexicographic successor of a sequence by finding the rightmost ascent, swapping the pivot with the smallest larger suffix value, and reversing the descending suffix into ascending order.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) pivot scan, suffix reversal, and successor swap` |
| **Space Complexity** | `O(n) copied output array` |

## Mathematical & Safety Invariants

- The output is a permutation of the input multiset.
- The output is lexicographically greater than the input exactly when the change flag is true.
- A fully descending sequence reports no successor and is returned unchanged.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.next_permutation_java_d69.UnitTests
```

---
© 2026 Igor Kan
