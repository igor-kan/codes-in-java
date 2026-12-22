package com.igorkan.modules.min_window_substring_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    String source = "ADOBECODEBANCXYZABCAQBC";
    String target = "ABC";
    for (int rep = 0; rep < 4000; rep++) {
        sink += core.minWindow(source, target).length();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("min_window_substring_d72 ns=" + ns + " sink=" + sink);
    }
}
