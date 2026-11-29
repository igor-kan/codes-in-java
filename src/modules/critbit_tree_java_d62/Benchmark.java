package com.igorkan.modules.critbit_tree_java_d62;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core tr = new Core();
        for (int i = 0; i < 256; i++) {
            char[] key = {(char) ('a' + i % 26), (char) ('a' + i / 26), (char) ('a' + i % 7)};
            tr.put(new String(key), i);
        }
        for (int it = 0; it < 2000; it++) {
            if (tr.get("aaa").isPresent()) {
                sink += tr.get("aaa").orElse(0L);
            }
        }
        long ns = System.nanoTime() - t0;
        System.out.println("critbit_tree_java_d62 ns=" + ns + " sink=" + sink);
    }
}
