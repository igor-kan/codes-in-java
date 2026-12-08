package com.igorkan.modules.reed_solomon_erasures_java_d66;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 20241234L;
    for (int trial = 0; trial < 40; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int k = 1 + (int) ((seed >>> 1) % 6L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = Math.min(10, k + (int) ((seed >>> 1) % 5L));
        Types.RsLayout layout = new Types.RsLayout(n, k);
        int[] message = new int[k];
        for (int i = 0; i < k; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            message[i] = (int) ((seed >>> 33) & 0xFFL);
        }
        int[] code = core.encode(layout, message);
        if (code.length != n) {
            throw new AssertionError("trial " + trial + " codeword length");
        }
        int erasable = n - k;
        boolean[] erased = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            if (count < erasable && Math.floorMod(seed, 3L) == 0L) {
                erased[i] = true;
                count++;
            }
        }
        int[] recovered = core.decode(layout, code, erased);
        if (recovered == null) {
            throw new AssertionError("trial " + trial + " failed with " + count + " erasures");
        }
        for (int i = 0; i < n; i++) {
            if (recovered[i] != code[i]) {
                throw new AssertionError("trial " + trial + " symbol " + i);
            }
        }
        boolean[] over = new boolean[n];
        int extra = n - k + 1;
        for (int i = 0; i < n && extra > 0; i++) {
            over[i] = true;
            extra--;
        }
        if (core.decode(layout, code, over) != null) {
            throw new AssertionError("trial " + trial + " over-erased word accepted");
        }
    }
    }
}
