package com.igorkan.modules.run_length_codec_java_d68;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 4096; i++) {
        sb.append((char) ('a' + (i / 7) % 5));
    }
    String text = sb.toString();
    for (int rep = 0; rep < 500; rep++) {
        Types.Run[] runs = core.encode(text);
        sink += runs.length + core.decode(runs).length();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("run_length_codec_java_d68 ns=" + ns + " sink=" + sink);
    }
}
