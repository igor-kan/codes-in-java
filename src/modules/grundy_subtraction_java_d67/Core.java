package com.igorkan.modules.grundy_subtraction_java_d67;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.GrundyTable solve(int maxPile, int[] moves) {
        if (maxPile < 0) {
            return new Types.GrundyTable(new int[0], new boolean[0]);
        }
        ArrayList<Integer> legal = new ArrayList<>();
        for (int m : moves) {
            if (m > 0) {
                legal.add(m);
            }
        }
        int[] values = new int[maxPile + 1];
        boolean[] wins = new boolean[maxPile + 1];
        boolean[] seen = new boolean[legal.size() + 2];
        for (int pile = 1; pile <= maxPile; pile++) {
            Arrays.fill(seen, false);
            for (int m : legal) {
                if (m <= pile) {
                    int g = values[pile - m];
                    if (g < seen.length) {
                        seen[g] = true;
                    }
                }
            }
            int mex = 0;
            while (mex < seen.length && seen[mex]) {
                mex++;
            }
            values[pile] = mex;
            wins[pile] = mex != 0;
        }
        return new Types.GrundyTable(values, wins);
    }
}
