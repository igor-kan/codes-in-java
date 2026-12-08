# Euler Pentagonal Partition Counter (`euler_partition_java_d66`)

> Category: **Combinatorics** | Language: **Java 21**

## Overview

Counts integer partitions with Euler's generalized pentagonal number recurrence and counts partitions into distinct parts with a descending 0/1 dynamic program that agrees with the classical odd-parts identity.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) pentagonal recurrence for p(n) and O(n^2) subset dynamic program for distinct partitions` |
| **Space Complexity** | `O(n) rolling table of partition counts` |

## Mathematical & Safety Invariants

- The partition count of n equals the number of nonincreasing sequences of positive integers summing to n.
- The distinct-partition count of n equals the partition count of n into odd parts.
- The recurrence reproduces the base value p(0) = 1 and the initial sequence one through ten.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.euler_partition_java_d66.UnitTests
```

---
© 2026 Igor Kan
