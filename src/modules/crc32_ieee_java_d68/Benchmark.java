package com.igorkan.modules.crc32_ieee_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    byte[] data = new byte[4096];
    for (int i = 0; i < data.length; i++) {
        data[i] = (byte) (i * 13);
    }
    for (int rep = 0; rep < 2000; rep++) {
        sink += core.compute(data).value();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("crc32_ieee_java_d68 ns=" + ns + " sink=" + sink);
    }
}
