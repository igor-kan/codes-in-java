package com.igorkan.modules.dancing_links_exact_cover_java_d63;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core solver = new Core();
        long seed = 0x2545f4914f6cdd1dL;
        int columns = 4;
        for (int trial = 0; trial < 20; trial++) {
            int[][] rows = new int[6][];
            for (int r = 0; r < rows.length; r++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int mask = (int) ((seed >>> 7) % ((1 << columns) - 1L)) + 1;
                int[] members = new int[Integer.bitCount(mask)];
                int pos = 0;
                for (int c = 0; c < columns; c++) {
                    if ((mask & (1 << c)) != 0) {
                        members[pos] = c;
                        pos++;
                    }
                }
                rows[r] = members;
            }
            int[] solution = solver.solve(columns, rows);
            int bruteMask = -1;
            for (int mask = 1; mask < (1 << rows.length); mask++) {
                int covered = 0;
                boolean valid = true;
                for (int r = 0; r < rows.length; r++) {
                    if ((mask & (1 << r)) == 0) {
                        continue;
                    }
                    for (int c : rows[r]) {
                        if ((covered & (1 << c)) != 0) {
                            valid = false;
                        }
                        covered |= 1 << c;
                    }
                }
                if (valid && covered == (1 << columns) - 1) {
                    bruteMask = mask;
                    break;
                }
            }
            if ((solution == null) != (bruteMask < 0)) {
                throw new AssertionError("existence mismatch in trial " + trial);
            }
            if (solution != null) {
                int covered = 0;
                for (int row : solution) {
                    for (int column : rows[row]) {
                        if ((covered & (1 << column)) != 0) {
                            throw new AssertionError("property cover overlap");
                        }
                        covered |= 1 << column;
                    }
                }
                if (covered != (1 << columns) - 1) {
                    throw new AssertionError("property cover incomplete");
                }
            }
        }
    }
}
