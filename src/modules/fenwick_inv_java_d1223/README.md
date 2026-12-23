# Coordinate-Compressed Fenwick Tree Inversion Counter (`fenwick_inv_java_d1223`)

> Category: **Range Queries** | Language: **Java 21**

## Overview

Counts exact out-of-order pairs (i < j, a[i] > a[j]) over arbitrary signed integer keys using sorted rank mapping and a Binary Indexed Tree.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) rank compression and BIT suffix queries` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- Matches exact O(N^2) brute-force inversion count even with duplicates and negative numbers.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.fenwick_inv_java_d1223.UnitTests
```

---
© 2026 Igor Kan
