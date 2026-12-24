# O(1) Bounded LRU Cache Built on LinkedHashMap Access-Order (`lru_java_d1224`)

> Category: **Caching & Eviction** | Language: **Java 21**

## Overview

Wraps LinkedHashMap(accessOrder=true) with removeEldestEntry override for constant-time bounded least-recently-used eviction.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) get and put with access-order eviction hook` |
| **Space Complexity** | `O(C)` |

## Mathematical & Safety Invariants

- Resident entry count never exceeds capacity.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.lru_java_d1224.UnitTests
```

---
© 2026 Igor Kan
