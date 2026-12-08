# Sprague-Grundy Subtraction Game Solver (`grundy_subtraction_java_d67`)

> Category: **Game Theory** | Language: **Java 21**

## Overview

Computes Grundy numbers for the impartial subtraction game in which a player removes any allowed positive amount not exceeding the pile, taking the mex of every reachable successor value, and reports both the full table and the winning flag for each position.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n * m) mex dynamic program over pile sizes and legal moves` |
| **Space Complexity** | `O(n) Grundy values and win flags` |

## Mathematical & Safety Invariants

- The Grundy value of a position is the mex of the Grundy values of all positions reachable by one legal move.
- A non-zero Grundy value marks a winning position for the player to move.
- Removing from an empty pile is never legal and leaves the Grundy value zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.grundy_subtraction_java_d67.UnitTests
```

---
© 2026 Igor Kan
