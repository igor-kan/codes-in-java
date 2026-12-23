# Tokenized Inverted Index with Positional Postings and Boolean Queries (`inverted_index_postings_d73`)

> Category: **Information Retrieval** | Language: **Java 21**

## Overview

Builds a deterministic inverted index from documents by lowercasing alphanumeric tokens and recording per-document term positions, then answers conjunctive intersection and disjunctive union queries over sorted document identifier lists.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(tokens) index build plus O(sum postings) intersection and union queries` |
| **Space Complexity** | `O(tokens) positional posting lists and term dictionary` |

## Mathematical & Safety Invariants

- Posting lists for every term list document identifiers in strictly increasing order.
- Position lists within each posting are strictly increasing valid token offsets.
- Intersection results contain only documents containing every queried term, while union results contain documents containing at least one.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.inverted_index_postings_d73.UnitTests
```

---
© 2026 Igor Kan
