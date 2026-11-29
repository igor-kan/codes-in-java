package com.igorkan.modules.range_coder_arith_java_d62;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core c = new Core();
        byte[] data = new byte[512];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) ((i * 29) % 251);
        }
        for (int it = 0; it < 5000; it++) {
            sink += c.encode(data).length;
        }
        long ns = System.nanoTime() - t0;
        System.out.println("range_coder_arith_java_d62 ns=" + ns + " sink=" + sink);
    }
}
