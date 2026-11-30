package com.igorkan.modules.minhash_bottomk_java_d63;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        java.util.List<String> first = java.util.Arrays.asList("red", "green", "blue", "green");
        java.util.List<String> second = java.util.Arrays.asList("blue", "red", "green");
        long[] a = core.signature(first, 8);
        long[] b = core.signature(second, 8);
        if (a.length != 3 || !java.util.Arrays.equals(a, b)) {
            throw new AssertionError("set signatures differ");
        }
        if (core.jaccard(a, b) != 1.0) {
            throw new AssertionError("identical sets must score one");
        }
        long[] c = core.signature(java.util.Arrays.asList("cyan", "magenta"), 8);
        if (core.jaccard(a, c) != 0.0) {
            throw new AssertionError("disjoint sets must score zero");
        }
        long[] truncated = core.signature(first, 2);
        if (truncated.length != 2 || truncated[0] >= truncated[1]) {
            throw new AssertionError("bad truncation");
        }
        if (core.jaccard(new long[0], new long[0]) != 1.0) {
            throw new AssertionError("empty sketches");
        }
        Invariants.ensure(true, "unit ok");
    }
}
