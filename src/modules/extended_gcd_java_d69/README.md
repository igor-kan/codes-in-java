# Extended Euclidean Bezout Coefficient Solver (`extended_gcd_java_d69`)

> Category: **Number Theory** | Language: **Java 21**

## Overview

Computes the greatest common divisor of two integers together with a Bezout pair that reproduces it, by running the Euclidean remainder descent while carrying the two coefficient columns and normalising the terminating remainder to be non-negative.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log min(|a|, |b|)) iterative quotient descent` |
| **Space Complexity** | `O(1) auxiliary coefficient registers` |

## Mathematical & Safety Invariants

- The returned gcd is non-negative and divides both inputs.
- The Bezout identity a*x + b*y = gcd holds for every input pair.
- Two zero inputs return gcd zero with the identity coefficients one and zero.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.extended_gcd_java_d69.UnitTests
```

---
© 2026 Igor Kan
