package com.igorkan.modules.max_subrectangle_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 555111L;
    for (int trial = 0; trial < 120; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int rows = 1 + (int) ((seed >>> 1) % 4L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int cols = 1 + (int) ((seed >>> 1) % 4L);
        long[][] matrix = new long[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                matrix[r][c] = Math.floorMod(seed, 19L) - 9L;
            }
        }
        long want = Long.MIN_VALUE / 4L;
        for (int top = 0; top < rows; top++) {
            for (int bottom = top; bottom < rows; bottom++) {
                for (int left = 0; left < cols; left++) {
                    for (int right = left; right < cols; right++) {
                        long total = 0L;
                        for (int r = top; r <= bottom; r++) {
                            for (int c = left; c <= right; c++) {
                                total += matrix[r][c];
                            }
                        }
                        if (total > want) {
                            want = total;
                        }
                    }
                }
            }
        }
        Types.MatrixRect best = core.bestRectangle(matrix);
        if (best.sum() != want) {
            throw new AssertionError("trial " + trial + " sum " + best.sum() + " want " + want);
        }
        if (best.top() < 0 || best.left() < 0 || best.bottom() >= rows
                || best.right() >= cols || best.top() > best.bottom() || best.left() > best.right()) {
            throw new AssertionError("trial " + trial + " rectangle bounds");
        }
        long total = 0L;
        for (int r = best.top(); r <= best.bottom(); r++) {
            for (int c = best.left(); c <= best.right(); c++) {
                total += matrix[r][c];
            }
        }
        if (total != best.sum()) {
            throw new AssertionError("trial " + trial + " reported sum");
        }
    }
    }
}
