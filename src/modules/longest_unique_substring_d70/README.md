# Longest Repeat-Free Substring Sliding Window (`longest_unique_substring_d70`)

> Category: **String Algorithms** | Language: **Java 21**

## Overview

Finds the length of the longest contiguous substring that contains no repeated character by advancing one window and moving its left edge past the previous occurrence of the repeated character.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) single pass with a last-seen index table` |
| **Space Complexity** | `O(1) fixed last-seen table over the char domain` |

## Mathematical & Safety Invariants

- The reported length never exceeds the input length.
- A non-empty input always reports a length of at least one.
- The reported optimal window contains only distinct characters.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.longest_unique_substring_d70.UnitTests
```

---
© 2026 Igor Kan
