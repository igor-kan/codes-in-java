package com.igorkan.modules.minhash_bottomk_java_d63;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        java.util.List<String> tokens = new java.util.ArrayList<>();
        for (int i = 0; i < 128; i++) {
            tokens.add("event-" + i);
        }
        Core core = new Core();
        for (int it = 0; it < 200; it++) {
            long[] sketch = core.signature(tokens, 16);
            sink += sketch.length;
        }
        long ns = System.nanoTime() - t0;
        System.out.println("minhash_bottomk_java_d63 ns=" + ns + " sink=" + sink);
    }
}
