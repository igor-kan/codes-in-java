# Bottom-k MinHash Jaccard Sketch Estimator (`minhash_bottomk_java_d63`)

> Category: **Similarity Sketches** | Language: **Java 21**

## Overview

Computes a bottom-k MinHash signature of a token multiset by hashing, sorting, and retaining the k smallest distinct values, then estimates Jaccard similarity from sketch intersection size.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n log n) token hashing and sorting plus O(k) sketch comparison` |
| **Space Complexity** | `O(n + k) hash buffers` |

## Mathematical & Safety Invariants

- Signatures are strictly ascending and never longer than k.
- Identical token sets produce identical sketches and similarity one.
- Disjoint token sets produce zero estimated similarity.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.minhash_bottomk_java_d63.UnitTests
```

---
© 2026 Igor Kan
