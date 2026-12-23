package com.igorkan.modules.kmp_search_java_d1223;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        for (int it = 0; it < 200; ++it) sink += c.countMatches("ababcababcabab", "abab");
        long ns = System.nanoTime() - t0;
        System.out.println("kmp_search_java_d1223 ns=" + ns + " sink=" + sink);
    }
}
