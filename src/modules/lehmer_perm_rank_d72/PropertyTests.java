package com.igorkan.modules.lehmer_perm_rank_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long[] fact = new long[11];
    fact[0] = 1L;
    for (int i = 1; i <= 10; i++) {
        fact[i] = fact[i - 1] * (long) i;
    }
    long seed = 720300L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 9L);
        long total = fact[n];
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        long rank = (seed >>> 1) % total;
        Types.PermCode code = core.unrank(n, rank);
        if (code.permutation().length != n) {
            throw new AssertionError("trial " + trial + " length mismatch");
        }
        boolean[] seen = new boolean[n + 1];
        for (int value : code.permutation()) {
            if (value < 1 || value > n || seen[value]) {
                throw new AssertionError("trial " + trial + " invalid permutation");
            }
            seen[value] = true;
        }
        long back = core.rankOf(code.permutation());
        if (back != code.rank()) {
            throw new AssertionError("trial " + trial + " rank roundtrip " + back + " vs " + code.rank());
        }
        long direct = core.rankOf(code.permutation());
        if (direct < 0L || direct >= total) {
            throw new AssertionError("trial " + trial + " rank out of range");
        }
        if (rank == 0L && !core.unrank(n, 0L).equals(code) && n > 0 && code.rank() != 0L) {
            throw new AssertionError("trial " + trial + " zero rank consistency");
        }
    }
    for (int n = 1; n <= 8; n++) {
        int[] identity = new int[n];
        int[] reversed = new int[n];
        for (int i = 0; i < n; i++) {
            identity[i] = i + 1;
            reversed[i] = n - i;
        }
        if (core.rankOf(identity) != 0L) {
            throw new AssertionError("identity rank length " + n);
        }
        if (core.rankOf(reversed) != fact[n] - 1L) {
            throw new AssertionError("reverse rank length " + n);
        }
    }
    }
}
