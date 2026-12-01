package com.igorkan.modules.longest_palindromic_subseq_java_d64;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        String text = "racecarannakayaklevelcivic";
        Core core = new Core();
        for (int it = 0; it < 500; it++) {
            sink += core.longestPalindromeSubsequence(text).length();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("longest_palindromic_subseq_java_d64 ns=" + ns + " sink=" + sink);
    }
}
