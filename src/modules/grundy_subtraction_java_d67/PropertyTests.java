package com.igorkan.modules.grundy_subtraction_java_d67;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 8675309L;
    for (int trial = 0; trial < 80; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int limit = 1 + (int) ((seed >>> 1) % 30L);
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int moveCount = 1 + (int) ((seed >>> 1) % 4L);
        int[] moves = new int[moveCount];
        for (int k = 0; k < moveCount; k++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            moves[k] = 1 + (int) ((seed >>> 1) % 6L);
        }
        Types.GrundyTable table = core.solve(limit, moves);
        for (int p = 0; p <= limit; p++) {
            boolean[] reachable = new boolean[moves.length + 2];
            for (int m : moves) {
                if (m <= p) {
                    int g = table.values()[p - m];
                    if (g < reachable.length) {
                        reachable[g] = true;
                    }
                }
            }
            int mex = 0;
            while (mex < reachable.length && reachable[mex]) {
                mex++;
            }
            if (table.values()[p] != mex) {
                throw new AssertionError("trial " + trial + " position " + p);
            }
            if (table.wins()[p] != (mex != 0)) {
                throw new AssertionError("trial " + trial + " win flag " + p);
            }
        }
    }
    }
}
