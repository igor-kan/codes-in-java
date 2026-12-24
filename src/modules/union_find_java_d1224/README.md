# Path-Halving Union-by-Rank Disjoint Set Partition (`union_find_java_d1224`)

> Category: **Disjoint Sets** | Language: **Java 21**

## Overview

Maintains equivalence classes with iterative path halving and live component counting.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(alpha(N)) amortized union and connected query` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- Component count equals N minus number of successful disjoint merges.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.union_find_java_d1224.UnitTests
```

---
© 2026 Igor Kan
