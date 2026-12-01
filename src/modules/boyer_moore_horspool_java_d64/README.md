# Boyer-Moore-Horspool Bad-Character Scanner (`boyer_moore_horspool_java_d64`)

> Category: **String Matching** | Language: **Java 21**

## Overview

Locates the first occurrence of a pattern in a text with the Boyer-Moore-Horspool heuristic, comparing right-to-left and advancing by the last-character bad-character shift table while counting comparisons.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n * m) worst case with O(n/m) typical skip distance from the last-character table` |
| **Space Complexity** | `O(256) shift table plus constant state` |

## Mathematical & Safety Invariants

- A non-negative result points at the first matching window.
- The reported index equals the result of a straightforward first-occurrence scan.
- An empty pattern matches at index zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.boyer_moore_horspool_java_d64.UnitTests
```

---
© 2026 Igor Kan
