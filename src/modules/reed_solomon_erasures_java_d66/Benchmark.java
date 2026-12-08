package com.igorkan.modules.reed_solomon_erasures_java_d66;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    Types.RsLayout layout = new Types.RsLayout(12, 8);
    int[] message = new int[8];
    for (int i = 0; i < message.length; i++) {
        message[i] = (i * 17 + 3) & 0xFF;
    }
    int[] code = core.encode(layout, message);
    boolean[] erased = {false, true, false, true, false, false, false, false, false, false, false, false};
    for (int rep = 0; rep < 200; rep++) {
        int[] out = core.decode(layout, code, erased);
        if (out != null) {
            sink += out[0] + out[6];
        }
    }
        long ns = System.nanoTime() - t0;
        System.out.println("reed_solomon_erasures_java_d66 ns=" + ns + " sink=" + sink);
    }
}
