package com.igorkan.modules.tdigest_quantile_java_d62;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core d1 = new Core(64.0);
        Core d2 = new Core(64.0);
        long seed = 0x9e3779b97f4a7c15L;
        for (int i = 0; i < 600; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            double v = ((seed >>> 1) % 1000L) / 10.0;
            if (i % 2 == 0) {
                d1.add(v);
            } else {
                d2.add(v);
            }
        }
        d1.merge(d2);
        if (d1.count() != 600) throw new AssertionError("merged count " + d1.count());
        if (d1.min() > d1.max()) throw new AssertionError("bounds inverted");
        double prev = d1.quantile(0.0);
        for (int step = 1; step <= 40; step++) {
            double v = d1.quantile(step / 40.0);
            if (v < prev) throw new AssertionError("merged quantiles not monotone");
            if (v < d1.min() || v > d1.max()) throw new AssertionError("merged quantile out of bounds");
            prev = v;
        }
        if (d1.summary().bins() > 300) {
            throw new AssertionError("too many centroids: " + d1.summary().bins());
        }
    }
}
