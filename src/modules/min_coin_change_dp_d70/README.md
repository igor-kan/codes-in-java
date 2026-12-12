# Unbounded Minimum Coin Change Solver (`min_coin_change_dp_d70`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes the fewest coins whose positive denominations sum exactly to a target amount using an unbounded bottom-up recurrence, and reports infeasibility when no combination reaches the target.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(amount * coinCount) bottom-up unbounded knapsack recurrence` |
| **Space Complexity** | `O(amount) minimum-coin accumulator` |

## Mathematical & Safety Invariants

- A feasible answer never uses more coins than the target amount.
- A zero target is always feasible with zero coins.
- A reported zero coin count only occurs for a feasible zero target.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.min_coin_change_dp_d70.UnitTests
```

---
© 2026 Igor Kan
