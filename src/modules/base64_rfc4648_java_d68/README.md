# RFC 4648 Base64 Alphanumeric Codec (`base64_rfc4648_java_d68`)

> Category: **Encoding** | Language: **Java 21**

## Overview

Encodes arbitrary bytes into the standard base64 alphabet with canonical equals padding and decodes text back into bytes by streaming six-bit symbols into eight-bit groups, tracking the number of inserted pad characters.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) quad packing for encoding and six-bit streaming for decoding` |
| **Space Complexity** | `O(n) output buffer proportional to input size` |

## Mathematical & Safety Invariants

- Decoding the encoding of any byte array recovers the original bytes exactly.
- Every encoded string has a length that is a multiple of four.
- The padding count is zero, one, or two and matches the input remainder modulo three.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.base64_rfc4648_java_d68.UnitTests
```

---
© 2026 Igor Kan
