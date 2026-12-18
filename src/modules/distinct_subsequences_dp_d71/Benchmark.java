package com.igorkan.modules.distinct_subsequences_dp_d71;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    String text = "abacabadabacabaeabcdeafghijklmnop";
    for (int rep = 0; rep < 3000; rep++) {
        sink += core.countDistinct(text).count();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("distinct_subsequences_dp_d71 ns=" + ns + " sink=" + sink);
    }
}
