package com.igorkan.modules.boyer_moore_horspool_java_d64;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        String text = "the quick brown fox jumps over the lazy dog";
        String pattern = "lazy";
        Core core = new Core();
        for (int it = 0; it < 500; it++) {
            sink += core.search(text, pattern).index() + 1L;
        }
        long ns = System.nanoTime() - t0;
        System.out.println("boyer_moore_horspool_java_d64 ns=" + ns + " sink=" + sink);
    }
}
