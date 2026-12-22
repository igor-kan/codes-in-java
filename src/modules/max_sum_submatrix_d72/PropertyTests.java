package com.igorkan.modules.max_sum_submatrix_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 720400L;
    for (int trial = 0; trial < 120; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int rows = 1 + (int) ((seed >>> 1) % 5L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int cols = 1 + (int) ((seed >>> 1) % 6L);
        int[][] matrix = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                matrix[r][c] = (int) ((seed >>> 1) % 21L) - 8;
            }
        }
        long want = Long.MIN_VALUE;
        for (int top = 0; top < rows; top++) {
            for (int bottom = top; bottom < rows; bottom++) {
                for (int left = 0; left < cols; left++) {
                    for (int right = left; right < cols; right++) {
                        long sum = 0L;
                        for (int r = top; r <= bottom; r++) {
                            for (int c = left; c <= right; c++) {
                                sum += matrix[r][c];
                            }
                        }
                        if (sum > want) {
                            want = sum;
                        }
                    }
                }
            }
        }
        Types.SubmatrixResult got = core.maxSubmatrix(matrix);
        if (got.maxSum() != want) {
            throw new AssertionError("trial " + trial + " got " + got.maxSum() + " want " + want);
        }
        if (got.top() < 0 || got.left() < 0 || got.bottom() < got.top() || got.right() < got.left()
                || got.bottom() >= rows || got.right() >= cols) {
            throw new AssertionError("trial " + trial + " invalid bounds " + got);
        }
        long verify = 0L;
        for (int r = got.top(); r <= got.bottom(); r++) {
            for (int c = got.left(); c <= got.right(); c++) {
                verify += matrix[r][c];
            }
        }
        if (verify != got.maxSum()) {
            throw new AssertionError("trial " + trial + " coordinate sum mismatch");
        }
    }
    }
}
