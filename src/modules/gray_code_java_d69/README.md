# Reflected Binary Gray Codec and Sequencer (`gray_code_java_d69`)

> Category: **Bit Manipulation** | Language: **Java 21**

## Overview

Implements the reflected binary Gray code through the single-shift exclusive-or encoding, the folded exclusive-or decoding, and a sequence builder whose neighbours differ in exactly one bit.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) encode and O(log value) decode with O(2^bits) sequence build` |
| **Space Complexity** | `O(2^bits) sequence array` |

## Mathematical & Safety Invariants

- Encoding and then decoding any 64-bit value recovers it exactly.
- Consecutive codewords in a built sequence differ in exactly one bit.
- A sequence of k bits contains exactly two to the k distinct codewords.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.gray_code_java_d69.UnitTests
```

---
© 2026 Igor Kan
