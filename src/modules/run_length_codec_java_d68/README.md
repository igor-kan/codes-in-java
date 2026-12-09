# Run-Length Encoding Pair Codec (`run_length_codec_java_d68`)

> Category: **Data Compression** | Language: **Java 21**

## Overview

Compresses a text into maximal equal-symbol runs and expands the descriptor array back into the original text, exposing both the run length vector and the reconstructed string so round trips can be verified exactly.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n) single scan for encoding and O(total runs) reconstruction` |
| **Space Complexity** | `O(runs) run descriptors` |

## Mathematical & Safety Invariants

- Adjacent encoded runs always carry distinct symbols.
- The sum of the run lengths equals the length of the original text.
- Decoding the encoding of any text recovers that text exactly.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.run_length_codec_java_d68.UnitTests
```

---
© 2026 Igor Kan
