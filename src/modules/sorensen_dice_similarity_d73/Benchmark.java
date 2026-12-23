package com.igorkan.modules.sorensen_dice_similarity_d73;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
String left = "abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz";
String right = "abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxzy";
for (int rep = 0; rep < 4000; rep++) {
    sink += (long) (core.compare(left, right).coefficient() * 1000.0);
}
        long ns = System.nanoTime() - t0;
        System.out.println("sorensen_dice_similarity_d73 ns=" + ns + " sink=" + sink);
    }
}
