package com.igorkan.modules.gap_buffer_text_java_d62;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core g = new Core();
        g.insert("the quick brown fox jumps over the lazy dog");
        for (int it = 0; it < 200000; it++) {
            g.moveLeft(1);
            g.insert("x");
            g.deleteBack(1);
            g.moveRight(1);
            sink += g.length();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("gap_buffer_text_java_d62 ns=" + ns + " sink=" + sink);
    }
}
