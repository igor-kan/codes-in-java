package com.igorkan.modules.splay_tree_java_d65;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
        Types.SplaySet set = core.create();
        for (int i = 0; i < 2000; i++) {
            core.insert(set, ((long) i * 2654435761L) % 100003L);
        }
        long acc = 0L;
        for (int i = 0; i < 2000; i++) {
            if (core.contains(set, ((long) i * 2654435761L) % 100003L)) {
                acc++;
            }
        }
        sink += acc;
        long ns = System.nanoTime() - t0;
        System.out.println("splay_tree_java_d65 ns=" + ns + " sink=" + sink);
    }
}
