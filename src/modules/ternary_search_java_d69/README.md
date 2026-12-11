# Integer Ternary Search Unimodal Peak Locator (`ternary_search_java_d69`)

> Category: **Search Algorithms** | Language: **Java 21**

## Overview

Locates the maximum of a strictly unimodal integer sequence by probing two interior thirds, discarding the third that cannot hold the peak, and scanning the final two-element window exactly.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log n) two-probe interval narrowing plus O(1) cleanup` |
| **Space Complexity** | `O(1) auxiliary indices` |

## Mathematical & Safety Invariants

- The returned index always addresses an element of the input.
- For a strictly bitonic input the returned index is the unique peak.
- The returned value is never smaller than any element of the input.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.ternary_search_java_d69.UnitTests
```

---
© 2026 Igor Kan
