package com.igorkan.modules.zeckendorf_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    for (long n = 0L; n <= 400L; n++) {
        Types.ZeckendorfForm form = core.represent(n);
        if (form.total() != n) {
            throw new AssertionError("n=" + n + " total=" + form.total());
        }
        long[] fib = Core.fibonacciTable(n);
        long sum = 0L;
        int prev = -2;
        for (int index : form.indices()) {
            if (index < 0 || index >= fib.length) {
                throw new AssertionError("n=" + n + " index=" + index);
            }
            if (index - prev < 2) {
                throw new AssertionError("n=" + n + " consecutive indices");
            }
            prev = index;
            sum += fib[index];
        }
        if (sum != n) {
            throw new AssertionError("n=" + n + " reconstruction");
        }
    }
    long seed = 777001L;
    for (int trial = 0; trial < 100; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long n = Math.floorMod(seed, 1000000L);
        if (core.represent(n).total() != n) {
            throw new AssertionError("trial " + trial + " total");
        }
    }
    }
}
