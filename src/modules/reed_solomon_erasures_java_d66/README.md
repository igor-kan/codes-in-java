# Reed-Solomon Erasure Codec over GF(256) (`reed_solomon_erasures_java_d66`)

> Category: **Coding Theory** | Language: **Java 21**

## Overview

Encodes a systematic Reed-Solomon code by interpolating the message symbols at the first k evaluation points of GF(256) and evaluating the unique polynomial at all n points, then reconstructs every symbol from any k surviving positions by Lagrange interpolation and rejects survivors inconsistent with the interpolated polynomial.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n * k^2) Lagrange interpolation over GF(256) for encoding and erasure decoding` |
| **Space Complexity** | `O(n + k) symbol buffers and O(k) interpolation accumulators` |

## Mathematical & Safety Invariants

- The first k encoded symbols equal the original message symbols.
- Decoding succeeds whenever at least k of n symbols survive erasure.
- A received word that disagrees with the interpolated polynomial at a surviving position is rejected.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.reed_solomon_erasures_java_d66.UnitTests
```

---
© 2026 Igor Kan
