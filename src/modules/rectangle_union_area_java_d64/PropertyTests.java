package com.igorkan.modules.rectangle_union_area_java_d64;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 0x1234abcd5678ef01L;
    for (int trial = 0; trial < 25; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int count = 1 + (int) ((seed >>> 6) % 8L);
        java.util.List<Types.Rect> rectangles = new java.util.ArrayList<>();
        boolean[][] grid = new boolean[8][8];
        for (int r = 0; r < count; r++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int x1 = (int) ((seed >>> 8) % 8L);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int y1 = (int) ((seed >>> 12) % 8L);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int width = 1 + (int) ((seed >>> 16) % 6L);
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int height = 1 + (int) ((seed >>> 20) % 6L);
            int x2 = Math.min(8, x1 + width);
            int y2 = Math.min(8, y1 + height);
            if (x1 == x2) {
                x1 = Math.max(0, x2 - 1);
            }
            if (y1 == y2) {
                y1 = Math.max(0, y2 - 1);
            }
            rectangles.add(new Types.Rect(x1, y1, x2, y2));
            for (int x = x1; x < x2; x++) {
                for (int y = y1; y < y2; y++) {
                    grid[x][y] = true;
                }
            }
        }
        long expected = 0L;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                if (grid[x][y]) {
                    expected++;
                }
            }
        }
        Types.UnionArea result = core.unionArea(rectangles);
        if (result.area() != expected) {
            throw new AssertionError("trial " + trial + " area " + result.area() + " != " + expected);
        }
        if (result.rectangles() != rectangles.size()) {
            throw new AssertionError("trial " + trial + " rectangle count mismatch");
        }
    }
    }
}
