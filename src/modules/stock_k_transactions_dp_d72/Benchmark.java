package com.igorkan.modules.stock_k_transactions_dp_d72;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
    int[] prices = {3, 3, 5, 0, 0, 3, 1, 4, 2, 7, 1, 9, 4, 6, 2, 8};
    for (int rep = 0; rep < 3000; rep++) {
        sink += core.maxProfit(prices, 3).maxProfit();
    }
        long ns = System.nanoTime() - t0;
        System.out.println("stock_k_transactions_dp_d72 ns=" + ns + " sink=" + sink);
    }
}
