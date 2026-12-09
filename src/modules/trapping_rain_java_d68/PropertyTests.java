package com.igorkan.modules.trapping_rain_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 246813L;
    for (int trial = 0; trial < 250; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 30L);
        int[] heights = new int[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            heights[i] = (int) ((seed >>> 1) % 25L);
        }
        long want = 0L;
        if (n > 0) {
            int[] leftMax = new int[n];
            int[] rightMax = new int[n];
            leftMax[0] = heights[0];
            for (int i = 1; i < n; i++) {
                leftMax[i] = Math.max(leftMax[i - 1], heights[i]);
            }
            rightMax[n - 1] = heights[n - 1];
            for (int i = n - 2; i >= 0; i--) {
                rightMax[i] = Math.max(rightMax[i + 1], heights[i]);
            }
            for (int i = 0; i < n; i++) {
                want += Math.min(leftMax[i], rightMax[i]) - heights[i];
            }
        }
        Types.TrapReport report = core.trapped(heights);
        if (report.volume() != want || report.columns() != n) {
            throw new AssertionError("trial " + trial + " got " + report.volume() + " want " + want);
        }
    }
    }
}
