package com.igorkan.modules.euler_partition_java_d66;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    Types.PartitionTable table = core.table(250);
    for (int rep = 0; rep < 200; rep++) {
        sink += table.values()[120];
    }
        long ns = System.nanoTime() - t0;
        System.out.println("euler_partition_java_d66 ns=" + ns + " sink=" + sink);
    }
}
