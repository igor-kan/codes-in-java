package com.igorkan.modules.euler_partition_java_d66;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    for (int n = 0; n <= 45; n++) {
        long[] dp = new long[n + 1];
        dp[0] = 1L;
        for (int part = 1; part <= n; part++) {
            for (int sum = part; sum <= n; sum++) {
                dp[sum] += dp[sum - part];
            }
        }
        if (core.count(n) != dp[n]) {
            throw new AssertionError("p(" + n + ") = " + core.count(n) + " want " + dp[n]);
        }
        long[] odd = new long[n + 1];
        odd[0] = 1L;
        for (int part = 1; part <= n; part += 2) {
            for (int sum = part; sum <= n; sum++) {
                odd[sum] += odd[sum - part];
            }
        }
        if (core.distinctCount(n) != odd[n]) {
            throw new AssertionError("q(" + n + ") = " + core.distinctCount(n) + " want " + odd[n]);
        }
    }
    long seed = 16180339L;
    for (int trial = 0; trial < 30; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) Math.floorMod(seed, 46L);
        long[] dp = new long[n + 1];
        dp[0] = 1L;
        for (int part = 1; part <= n; part++) {
            for (int sum = part; sum <= n; sum++) {
                dp[sum] += dp[sum - part];
            }
        }
        if (core.count(n) != dp[n]) {
            throw new AssertionError("trial " + trial + " p(" + n + ")");
        }
    }
    }
}
