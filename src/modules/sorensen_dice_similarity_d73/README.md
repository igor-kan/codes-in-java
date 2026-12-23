# Sorensen-Dice Character Bigram Similarity Coefficient (`sorensen_dice_similarity_d73`)

> Category: **String Similarity** | Language: **Java 21**

## Overview

Computes the Sorensen-Dice similarity coefficient between two strings by building the set of adjacent two-character bigrams for each input, counting shared bigrams, and returning twice the intersection size divided by the sum of both bigram set sizes with explicit degenerate handling.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(|a| + |b|) bigram set construction and intersection counting` |
| **Space Complexity** | `O(|a| + |b|) unique bigram hash sets` |

## Mathematical & Safety Invariants

- The coefficient for any pair of strings lies in the closed interval zero to one.
- The coefficient is symmetric when the two input strings are exchanged.
- A string compared with itself always yields coefficient one.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.sorensen_dice_similarity_d73.UnitTests
```

---
© 2026 Igor Kan
