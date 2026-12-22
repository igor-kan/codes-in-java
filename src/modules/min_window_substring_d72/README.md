# Minimum Window Substring Sliding Window (`min_window_substring_d72`)

> Category: **Sliding Window** | Language: **Java 21**

## Overview

Finds the shortest contiguous substring of source that contains every character of target with at least the required multiplicity by expanding the right pointer and shrinking the left pointer while the window remains valid.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n + m) two-pointer scan with constant-size character counters` |
| **Space Complexity** | `O(alphabet size) need and have count arrays` |

## Mathematical & Safety Invariants

- Any returned window contains the full target multiset.
- No shorter substring of source contains the full target multiset.
- An empty target returns an empty window located at index zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.min_window_substring_d72.UnitTests
```

---
© 2026 Igor Kan
