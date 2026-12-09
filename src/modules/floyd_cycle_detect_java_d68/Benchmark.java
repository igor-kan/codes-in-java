package com.igorkan.modules.floyd_cycle_detect_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] next = new int[512];
    for (int i = 0; i < next.length; i++) {
        next[i] = (int) ((i * 37L + 11L) % next.length);
    }
    for (int rep = 0; rep < 2000; rep++) {
        Types.CycleReport report = core.detect(next);
        sink += report.mu() + report.lambda();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("floyd_cycle_detect_java_d68 ns=" + ns + " sink=" + sink);
    }
}
