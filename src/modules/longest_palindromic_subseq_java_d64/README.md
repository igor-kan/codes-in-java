# Longest Palindromic Subsequence Interval DP (`longest_palindromic_subseq_java_d64`)

> Category: **Dynamic Programming** | Language: **Java 21**

## Overview

Finds a longest palindromic subsequence of a text with interval dynamic programming, then reconstructs the characters from the length table while expanding a left and right builder toward the middle.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n^2) interval dynamic programming with O(n) reconstruction` |
| **Space Complexity** | `O(n^2) length table plus O(n) output builder` |

## Mathematical & Safety Invariants

- The returned string is a palindrome subsequence of the input.
- Its length equals the classic longest-common-subsequence of the text with its reverse.
- The reported length equals the constructed string length.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.longest_palindromic_subseq_java_d64.UnitTests
```

---
© 2026 Igor Kan
