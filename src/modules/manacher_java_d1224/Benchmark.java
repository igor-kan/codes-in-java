package com.igorkan.modules.manacher_java_d1224;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        for (int it = 0; it < 200; ++it) sink += c.longestPalindromeLen("abacabaabba");
        long ns = System.nanoTime() - t0;
        System.out.println("manacher_java_d1224 ns=" + ns + " sink=" + sink);
    }
}
