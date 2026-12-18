# Greedy Maximum-Profit Job Sequencing with Deadlines (`job_sequencing_deadline_d71`)

> Category: **Greedy Scheduling** | Language: **Java 21**

## Overview

Selects a maximum-profit subset of unit-time jobs with deadlines by processing profits in descending order and using a disjoint-set parent table to place each accepted job into the latest free slot at or before its deadline.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(n log n + d + n alpha(d)) profit sort and union-find slot search` |
| **Space Complexity** | `O(n + d) ordering, parent, and slot arrays` |

## Mathematical & Safety Invariants

- Every scheduled job occupies a slot between 1 and its own deadline.
- No two scheduled jobs occupy the same slot.
- Reported total profit equals the sum of profits of the jobs referenced by the slots.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.job_sequencing_deadline_d71.UnitTests
```

---
© 2026 Igor Kan
