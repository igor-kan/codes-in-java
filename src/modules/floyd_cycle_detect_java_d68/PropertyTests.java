package com.igorkan.modules.floyd_cycle_detect_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 20260101L;
    for (int trial = 0; trial < 300; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = 1 + (int) ((seed >>> 1) % 12L);
        int[] next = new int[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            next[i] = (int) ((seed >>> 1) % n);
        }
        int[] first = new int[n];
        Arrays.fill(first, -1);
        int node = 0;
        int step = 0;
        while (first[node] == -1) {
            first[node] = step;
            node = next[node];
            step++;
        }
        int wantMu = first[node];
        int wantLambda = step - first[node];
        Types.CycleReport report = core.detect(next);
        if (!report.hasCycle() || report.mu() != wantMu || report.lambda() != wantLambda) {
            throw new AssertionError("trial " + trial + " got " + report.mu() + "/" + report.lambda()
                + " want " + wantMu + "/" + wantLambda);
        }
        if (report.mu() + report.lambda() > n) {
            throw new AssertionError("trial " + trial + " length bound");
        }
    }
    }
}
