# Linear-Time Manacher Longest Palindrome Length Solver (`manacher_java_d1224`)

> Category: **String Algorithms** | Language: **Java 21**

## Overview

Computes the maximum palindromic substring length across arbitrary Java strings in strict linear time.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) odd and even symmetry expansion` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- Matches exact length for odd and even centered palindromes.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.manacher_java_d1224.UnitTests
```

---
© 2026 Igor Kan
