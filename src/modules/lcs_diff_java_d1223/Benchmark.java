package com.igorkan.modules.lcs_diff_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        for (int it = 0; it < 200; ++it) sink += c.lcs("ABCDEFG", "ACDFEG").length();
        long ns = System.nanoTime() - t0;
        System.out.println("lcs_diff_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
