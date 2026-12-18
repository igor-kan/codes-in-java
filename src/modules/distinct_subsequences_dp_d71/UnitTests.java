package com.igorkan.modules.distinct_subsequences_dp_d71;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    String[] texts = {"", "a", "aa", "ab", "aba", "abc", "aaa", "abab", "banana", "abcabc"};
    long[] wants = {1L, 2L, 3L, 4L, 7L, 8L, 4L, 12L, 40L, 52L};
    for (int i = 0; i < texts.length; i++) {
        Types.DistinctResult got = core.countDistinct(texts[i]);
        if (got.count() != wants[i]) {
            throw new AssertionError("count " + texts[i] + " got " + got.count() + " want " + wants[i]);
        }
        if (got.sealed()) {
            throw new AssertionError("unexpected saturation for " + texts[i]);
        }
        if (texts[i].isEmpty() && got.count() != 1L) {
            throw new AssertionError("empty string must have one subsequence");
        }
        if (!texts[i].isEmpty() && got.count() < 2L) {
            throw new AssertionError("non-empty string must have two subsequences");
        }
    }
        Invariants.ensure(true, "unit ok");
    }
}
