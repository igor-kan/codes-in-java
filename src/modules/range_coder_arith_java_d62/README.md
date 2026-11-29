# Adaptive Arithmetic Range Coder with Bit Underflow (`range_coder_arith_java_d62`)

> Category: **Entropy Coding** | Language: **Java 21**

## Overview

Encodes byte streams with an adaptive order-zero arithmetic coder that tracks cumulative frequencies, emits underflow bits through the classic E1/E2/E3 scaling loop, and terminates with an explicit end symbol.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n * A) encode and decode for alphabet size A, O(n) output bits` |
| **Space Complexity** | `O(A) frequency model plus O(n) bit buffer` |

## Mathematical & Safety Invariants

- Decoding an encoded stream reproduces the original bytes exactly.
- The frequency model is updated identically on the encoder and decoder paths.
- The end-of-stream symbol is never part of the decoded payload.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.range_coder_arith_java_d62.UnitTests
```

---
© 2026 Igor Kan
