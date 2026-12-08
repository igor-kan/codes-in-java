package com.igorkan.modules.stirling_bell_java_d66;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    Types.StirlingTriangle triangle = core.triangle(18);
    for (int rep = 0; rep < 300; rep++) {
        sink += triangle.rows()[18][9] + core.bell(20);
    }
        long ns = System.nanoTime() - t0;
        System.out.println("stirling_bell_java_d66 ns=" + ns + " sink=" + sink);
    }
}
