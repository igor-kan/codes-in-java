# Gusfield Z-Array Linear Pattern Match Counter (`z_algo_java_d1224`)

> Category: **String Algorithms** | Language: **Java 21**

## Overview

Computes Z-values over pattern + sentinel + text returning exact overlapping match occurrence count.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N + M) Z-box prefix match scan` |
| **Space Complexity** | `O(N + M)` |

## Mathematical & Safety Invariants

- Count equals exact overlapping occurrences of pattern within text.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.z_algo_java_d1224.UnitTests
```

---
© 2026 Igor Kan
