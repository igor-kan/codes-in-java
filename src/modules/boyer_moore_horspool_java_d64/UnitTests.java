package com.igorkan.modules.boyer_moore_horspool_java_d64;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.SearchResult found = core.search("ababababc", "abc");
        if (found.index() != 6 || found.comparisons() <= 0) {
            throw new AssertionError("expected index 6, got " + found);
        }
        if (core.search("hello world", "o w").index() != 4) {
            throw new AssertionError("o w lookup failed");
        }
        if (core.search("hello world", "xyz").index() != -1) {
            throw new AssertionError("absent pattern must miss");
        }
        if (core.search("anything", "").index() != 0) {
            throw new AssertionError("empty pattern must match at zero");
        }
        boolean threw = false;
        try {
            core.search(null, "x");
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("null text must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
