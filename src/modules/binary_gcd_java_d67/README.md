# Stein Binary Greatest Common Divisor Engine (`binary_gcd_java_d67`)

> Category: **Number Theory** | Language: **Java 21**

## Overview

Computes the greatest common divisor of two 64-bit integers with the binary Euclidean algorithm, stripping common factors of two through trailing-zero counts and replacing division by halving and subtraction until one operand vanishes.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log min(|a|, |b|)) common-factor shifts and subtract-halve rounds` |
| **Space Complexity** | `O(1) auxiliary scalars` |

## Mathematical & Safety Invariants

- The result divides both inputs exactly.
- The result equals the classical Euclidean greatest common divisor.
- The identities gcd(a, 0) = |a| and gcd(0, 0) = 0 hold for all inputs.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.binary_gcd_java_d67.UnitTests
```

---
© 2026 Igor Kan
