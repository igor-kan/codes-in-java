# Number Theoretic Transform Polynomial Convolution (`ntt_convolution_java_d63`)

> Category: **Polynomial Arithmetic** | Language: **Java 21**

## Overview

Multiplies integer polynomials exactly modulo 998244353 with iterative Cooley-Tukey number theoretic transforms, a modular pointwise product, and an inverse transform scaled by the modular inverse of the padded length.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O((n + m) log(n + m)) iterative radix-2 transforms over a prime field` |
| **Space Complexity** | `O(n + m) power-of-two coefficient buffers` |

## Mathematical & Safety Invariants

- Output length equals a.length + b.length - 1 for non-empty inputs.
- Every coefficient is a canonical residue in [0, 998244353).
- Convolution is commutative and matches naive quadratic multiplication.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.ntt_convolution_java_d63.UnitTests
```

---
© 2026 Igor Kan
