# Two-State Maximum Product Subarray Engine (`max_product_subarray_java_d69`)

> Category: **Arrays** | Language: **Java 21**

## Overview

Finds the largest product of any non-empty contiguous subarray by carrying both the running maximum and the running minimum, because a deeply negative prefix flips into the optimum when multiplied by the next negative value.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) single pass tracking running maximum and minimum products` |
| **Space Complexity** | `O(1) auxiliary scalars` |

## Mathematical & Safety Invariants

- The reported value is at least the largest single element of the input.
- An empty input reports zero without entering the scan.
- Reversing the input never changes the reported maximum product.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.max_product_subarray_java_d69.UnitTests
```

---
© 2026 Igor Kan
