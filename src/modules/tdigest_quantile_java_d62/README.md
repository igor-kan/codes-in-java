# Merging t-Digest Quantile Sketch with Arcsine Scale (`tdigest_quantile_java_d62`)

> Category: **Streaming Sketches** | Language: **Java 21**

## Overview

Accumulates a one-pass quantile sketch as weighted centroids, compressing them with the arcsine scale function so tails retain high resolution while the centroid count stays bounded.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(C log C) centroid sort per compression, O(C) quantile query` |
| **Space Complexity** | `O(compression) centroids` |

## Mathematical & Safety Invariants

- Every reported quantile lies within the observed minimum and maximum.
- Quantiles are nondecreasing in the requested probability.
- Merging two sketches preserves the total observation count.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.tdigest_quantile_java_d62.UnitTests
```

---
© 2026 Igor Kan
