package com.igorkan.modules.optimal_word_wrap_java_d66;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 27182818L;
    for (int trial = 0; trial < 120; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long width = 3L + (long) (int) ((seed >>> 1) % 6L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 8L);
        long[] lengths = new long[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            lengths[i] = 1L + Math.floorMod(seed, width);
        }
        Types.WrapResult result = core.wrap(lengths, width);
        long best = Long.MAX_VALUE;
        for (int mask = 0; mask < (1 << (n - 1)); mask++) {
            long lineLen = lengths[0];
            long total = 0L;
            boolean feasible = true;
            for (int i = 1; i < n; i++) {
                if ((mask & (1 << (i - 1))) != 0) {
                    if (lineLen > width) {
                        feasible = false;
                        break;
                    }
                    long slack = width - lineLen;
                    total += slack * slack;
                    lineLen = lengths[i];
                } else {
                    lineLen += 1L + lengths[i];
                }
            }
            if (!feasible || lineLen > width) {
                continue;
            }
            if (total < best) {
                best = total;
            }
        }
        if (best == Long.MAX_VALUE) {
            best = -1L;
        }
        if (result.cost() != best) {
            throw new AssertionError("trial " + trial + " cost " + result.cost() + " want " + best);
        }
        int[] brk = result.breaks();
        long reconstructed = 0L;
        for (int idx = 0; idx < brk.length && result.cost() >= 0L; idx++) {
            int start = brk[idx];
            int end = (idx + 1 < brk.length) ? brk[idx + 1] : n;
            if (start >= end) {
                reconstructed = -2L;
                break;
            }
            long lineLen = (end - start - 1);
            for (int w = start; w < end; w++) {
                lineLen += lengths[w];
            }
            if (lineLen > width) {
                reconstructed = -2L;
                break;
            }
            if (idx + 1 < brk.length) {
                long slack = width - lineLen;
                reconstructed += slack * slack;
            }
        }
        if (result.cost() >= 0L && reconstructed != result.cost()) {
            throw new AssertionError("trial " + trial + " reconstruction " + reconstructed);
        }
    }
    }
}
