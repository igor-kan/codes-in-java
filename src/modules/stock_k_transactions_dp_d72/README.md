# Stock Trading with at Most K Transactions (`stock_k_transactions_dp_d72`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Computes the maximum profit from at most k buy-then-sell stock transactions using two state arrays where buy[j] stores the best balance after buying with j transactions started and sell[j] the best profit after completing j transactions.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n * k) state-compressed buy/sell DP with O(n) quick path for large k` |
| **Space Complexity** | `O(k) buy and sell arrays` |

## Mathematical & Safety Invariants

- Profit is never negative because zero transactions are always permitted.
- The result is monotonically non-decreasing as k increases.
- When k covers half the days or more, the answer equals the sum of all positive adjacent gains.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.stock_k_transactions_dp_d72.UnitTests
```

---
© 2026 Igor Kan
