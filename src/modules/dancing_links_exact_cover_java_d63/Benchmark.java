package com.igorkan.modules.dancing_links_exact_cover_java_d63;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        int columns = 12;
        int[][] rows = new int[24][];
        for (int i = 0; i < 12; i++) {
            rows[i] = new int[] {i};
            rows[12 + i] = new int[] {i, (i + 1) % 12};
        }
        Core solver = new Core();
        for (int it = 0; it < 40; it++) {
            int[] solution = solver.solve(columns, rows);
            sink += solution == null ? 0 : solution.length;
        }
        long ns = System.nanoTime() - t0;
        System.out.println("dancing_links_exact_cover_java_d63 ns=" + ns + " sink=" + sink);
    }
}
