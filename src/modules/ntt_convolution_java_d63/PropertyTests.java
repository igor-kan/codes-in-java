package com.igorkan.modules.ntt_convolution_java_d63;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
        long seed = 0x5deece66dL;
        for (int trial = 0; trial < 6; trial++) {
            int na = 3 + trial;
            int nb = 2 + trial;
            long[] a = new long[na];
            long[] b = new long[nb];
            for (int i = 0; i < na; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                a[i] = (seed >>> 33) % 101L;
            }
            for (int i = 0; i < nb; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                b[i] = (seed >>> 33) % 101L;
            }
            long[] got = core.convolve(a, b);
            long[] want = new long[na + nb - 1];
            for (int i = 0; i < na; i++) {
                for (int j = 0; j < nb; j++) {
                    want[i + j] = (want[i + j] + a[i] * b[j]) % 998244353L;
                }
            }
            if (!java.util.Arrays.equals(got, want)) {
                throw new AssertionError("trial " + trial + " mismatch");
            }
            for (long value : got) {
                if (value < 0L || value >= 998244353L) {
                    throw new AssertionError("non-canonical residue " + value);
                }
            }
        }
    }
}
