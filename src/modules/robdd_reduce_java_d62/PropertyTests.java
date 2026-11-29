package com.igorkan.modules.robdd_reduce_java_d62;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        int n = 5;
        Core r = new Core(n);
        long seed = 0x243f6a8885a308d3L;
        List<Integer> pool = new ArrayList<>();
        for (int i = 0; i < n; i++) pool.add(r.variable(i));
        for (int round = 0; round < 8; round++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int a = pool.get((int) ((seed >>> 1) % pool.size()));
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int b = pool.get((int) ((seed >>> 1) % pool.size()));
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int choice = (int) ((seed >>> 1) % 3);
            int combined;
            if (choice == 0) {
                combined = r.and(a, b);
            } else if (choice == 1) {
                combined = r.or(a, b);
            } else {
                combined = r.xor(a, b);
            }
            pool.add(combined);
        }
        int root = pool.get(pool.size() - 1);
        long want = 0L;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean[] assignment = new boolean[n];
            for (int i = 0; i < n; i++) assignment[i] = (mask & (1 << i)) != 0;
            if (r.evaluate(root, assignment)) want++;
        }
        if (r.satCount(root) != want) {
            throw new AssertionError("sat count " + r.satCount(root) + " want " + want);
        }
        if (r.satCount(root) > (1L << n)) throw new AssertionError("sat count overflow");
    }
}
