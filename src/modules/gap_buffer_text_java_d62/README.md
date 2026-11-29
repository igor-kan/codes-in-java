# Cursor Gap Buffer with Amortized Constant-Time Editing (`gap_buffer_text_java_d62`)

> Category: **Text Buffers** | Language: **Java 21**

## Overview

Maintains editable byte text as two contiguous runs separated by a movable gap, so typing and backspacing near the cursor touch one cell while arbitrary cursor jumps rotate bytes through the gap.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) amortized insertion and backspace, O(k) cursor movement by k bytes` |
| **Space Complexity** | `O(text length) plus gap capacity` |

## Mathematical & Safety Invariants

- The cursor equals the start offset of the gap at every observable point.
- Cursor movement never changes the logical text, only the gap location.
- Deleting more characters than precede the cursor removes exactly the preceding text.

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
javac -d /tmp/jbuild *.java && java -ea -cp /tmp/jbuild com.igorkan.modules.gap_buffer_text_java_d62.UnitTests
```

---
© 2026 Igor Kan
