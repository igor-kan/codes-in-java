package com.igorkan.modules.gray_code_java_d69;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    Types.GraySequence sequence = core.buildGraySequence(12);
    for (int rep = 0; rep < 3000; rep++) {
        sink += core.grayDecode(sequence.codes()[42]);
    }
        long ns = System.nanoTime() - t0;
        System.out.println("gray_code_java_d69 ns=" + ns + " sink=" + sink);
    }
}
