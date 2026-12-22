package com.igorkan.modules.lehmer_perm_rank_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] permutation = {3, 1, 4, 2, 6, 5, 8, 7, 9};
    for (int rep = 0; rep < 5000; rep++) {
        sink += core.rankOf(permutation);
        sink += core.unrank(9, rep % 362880L).rank();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("lehmer_perm_rank_d72 ns=" + ns + " sink=" + sink);
    }
}
