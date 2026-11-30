package com.igorkan.modules.ntt_convolution_java_d63;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        long[] a = new long[256];
        long[] b = new long[256];
        for (int i = 0; i < 256; i++) {
            a[i] = i + 1L;
            b[i] = 2L * i + 1L;
        }
        Core core = new Core();
        for (int it = 0; it < 20; it++) {
            long[] out = core.convolve(a, b);
            sink += out.length + out[0];
        }
        long ns = System.nanoTime() - t0;
        System.out.println("ntt_convolution_java_d63 ns=" + ns + " sink=" + sink);
    }
}
