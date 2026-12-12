package com.igorkan.modules.longest_unique_substring_d70;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    String text = "abacabadabacabaeabcdeafghijklmnop";
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.longestUniqueSubstring(text);
    }
        long ns = System.nanoTime() - t0;
        System.out.println("longest_unique_substring_d70 ns=" + ns + " sink=" + sink);
    }
}
