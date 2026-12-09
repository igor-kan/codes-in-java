# CRC-32 IEEE 802.3 Bitwise Checksum Engine (`crc32_ieee_java_d68`)

> Category: **Checksums** | Language: **Java 21**

## Overview

Computes the CRC-32 IEEE 802.3 checksum of a byte array by folding each byte into a reflected 32-bit register eight times with the reversed 0xEDB88320 polynomial, then complementing the final register.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(8 * n) reflected polynomial bit folding` |
| **Space Complexity** | `O(1) running register` |

## Mathematical & Safety Invariants

- The checksum of an empty byte array is exactly zero.
- The checksum of the ASCII string 123456789 equals the canonical 0xCBF43926 residue.
- The returned value depends only on the byte content, not on chunking or allocation.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.crc32_ieee_java_d68.UnitTests
```

---
© 2026 Igor Kan
