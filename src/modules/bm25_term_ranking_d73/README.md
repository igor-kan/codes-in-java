# Okapi BM25 Probabilistic Document Ranking (`bm25_term_ranking_d73`)

> Category: **Information Retrieval** | Language: **Java 21**

## Overview

Ranks a corpus of term-id documents for a query using the Okapi BM25 formula with document-frequency inverse term weighting, k1 saturation, and average-length normalization, returning document identifiers ordered by descending score with ascending identifier tie-breaking.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(query_terms * documents * tokens) full-corpus scoring pass` |
| **Space Complexity** | `O(documents) score and ordering arrays` |

## Mathematical & Safety Invariants

- Every document appears exactly once in the returned ranking.
- Scores are finite and non-negative for every document.
- Ties in score are ordered by ascending document identifier.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.bm25_term_ranking_d73.UnitTests
```

---
© 2026 Igor Kan
