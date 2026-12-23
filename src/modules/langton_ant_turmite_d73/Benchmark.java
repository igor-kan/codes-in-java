package com.igorkan.modules.langton_ant_turmite_d73;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
for (int rep = 0; rep < 300; rep++) {
    sink += core.simulate(250, 0, 0, 0).blackCount();
}
        long ns = System.nanoTime() - t0;
        System.out.println("langton_ant_turmite_d73 ns=" + ns + " sink=" + sink);
    }
}
