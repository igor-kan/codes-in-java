package com.igorkan.modules.next_permutation_java_d69;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    final class BruteNext {
        long[] best;
        boolean found;
        boolean lexLess(long[] a, long[] b) {
            int limit = Math.min(a.length, b.length);
            for (int i = 0; i < limit; i++) {
                if (a[i] != b[i]) {
                    return a[i] < b[i];
                }
            }
            return a.length < b.length;
        }
        void rec(long[] cur, int k, long[] input) {
            if (k == cur.length) {
                if (lexLess(input, cur) && (!found || lexLess(cur, best))) {
                    best = java.util.Arrays.copyOf(cur, cur.length);
                    found = true;
                }
                return;
            }
            for (int i = k; i < cur.length; i++) {
                long tmp = cur[k];
                cur[k] = cur[i];
                cur[i] = tmp;
                rec(cur, k + 1, input);
                tmp = cur[k];
                cur[k] = cur[i];
                cur[i] = tmp;
            }
        }
    }
    long seed = 690200L;
    for (int trial = 0; trial < 120; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 7L);
        long[] values = new long[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            values[i] = ((seed >>> 1) % 3L);
        }
        long[] original = java.util.Arrays.copyOf(values, n);
        Types.PermutationStep step = core.next(values);
        BruteNext brute = new BruteNext();
        if (n >= 2) {
            brute.rec(java.util.Arrays.copyOf(values, n), 0, values);
        }
        if (step.changed() != brute.found) {
            throw new AssertionError("trial " + trial + " changed flag");
        }
        if (!java.util.Arrays.equals(values, original)) {
            throw new AssertionError("trial " + trial + " input mutated");
        }
        if (brute.found && !java.util.Arrays.equals(step.values(), brute.best)) {
            throw new AssertionError("trial " + trial + " successor mismatch");
        }
    }
    }
}
