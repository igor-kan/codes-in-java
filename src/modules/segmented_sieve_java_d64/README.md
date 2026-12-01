# Segmented Prime Sieve over Integer Ranges (`segmented_sieve_java_d64`)

> Category: **Number Theory** | Language: **Java 21**

## Overview

Enumerates all primes inside an integer interval by sieving base primes up to the square root of the upper bound and marking composites in a compressed segment, handling the zero and one edge cases explicitly.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(sqrt(H) log log H) base sieve plus O((H-L) log log H) segment marking` |
| **Space Complexity** | `O(sqrt(H) + (H-L)) boolean flags` |

## Mathematical & Safety Invariants

- Every reported value is prime and lies inside the requested interval.
- The reported primes are strictly increasing.
- The count equals the length of the returned prime array.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.segmented_sieve_java_d64.UnitTests
```

---
© 2026 Igor Kan
