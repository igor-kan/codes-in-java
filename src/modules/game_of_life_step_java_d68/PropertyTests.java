package com.igorkan.modules.game_of_life_step_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 770077L;
    for (int trial = 0; trial < 120; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int rows = 1 + (int) ((seed >>> 1) % 5L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int cols = 1 + (int) ((seed >>> 1) % 5L);
        boolean[] cells = new boolean[rows * cols];
        for (int i = 0; i < cells.length; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            cells[i] = ((seed >>> 1) & 1L) != 0L;
        }
        boolean[] want = new boolean[rows * cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int live = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = r + dr;
                        int nc = c + dc;
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && cells[nr * cols + nc]) {
                            live++;
                        }
                    }
                }
                want[r * cols + c] = cells[r * cols + c] ? (live == 2 || live == 3) : (live == 3);
            }
        }
        Types.LifeBoard result = core.step(new Types.LifeBoard(rows, cols, cells));
        if (result.rows() != rows || result.cols() != cols) {
            throw new AssertionError("trial " + trial + " dimensions");
        }
        for (int i = 0; i < want.length; i++) {
            if (result.cells()[i] != want[i]) {
                throw new AssertionError("trial " + trial + " cell " + i);
            }
        }
    }
    }
}
