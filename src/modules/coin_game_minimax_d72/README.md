# Optimal Coin Row Game Interval Minimax (`coin_game_minimax_d72`)

> Category: **Game Dynamic Programming** | Language: **Java 21**

## Overview

Solves the two-player coin row game where each player takes a coin from either end and both play optimally. The DP stores the maximum score difference the player to move can secure on each interval, then reconstructs both final totals from the interval sum.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) interval minimax score-difference DP` |
| **Space Complexity** | `O(n^2) score difference table` |

## Mathematical & Safety Invariants

- The two reported scores always sum to the total value of all coins.
- For non-negative coin values both scores are non-negative.
- With an even number of coins the first player never scores less than the second player.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.coin_game_minimax_d72.UnitTests
```

---
© 2026 Igor Kan
