# Binary Modular Exponentiation Residue Engine (`modular_pow_java_d68`)

> Category: **Number Theory** | Language: **Java 21**

## Overview

Raises a base to a non-negative exponent modulo a positive modulus using square-and-multiply reduction, keeping every intermediate product representable in a signed 64-bit register for moduli below the square-root of the long range.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log exponent) square-and-multiply residue reduction` |
| **Space Complexity** | `O(1) auxiliary scalars` |

## Mathematical & Safety Invariants

- The reported residue always lies in the half-open interval from zero to the modulus.
- A zero exponent yields the identity residue one modulo the modulus.
- The residue matches the mathematical power reduced modulo the modulus for every valid input.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.modular_pow_java_d68.UnitTests
```

---
© 2026 Igor Kan
