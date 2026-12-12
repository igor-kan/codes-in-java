package com.igorkan.modules.longest_unique_substring_d70;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 700100L;
    for (int trial = 0; trial < 200; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 12L);
        char[] chars = new char[n];
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            chars[i] = (char) ('a' + ((seed >>> 1) % 4L));
        }
        String text = new String(chars);
        int want = 0;
        for (int i = 0; i < n; i++) {
            boolean[] seen = new boolean[256];
            for (int j = i; j < n; j++) {
                char c = chars[j];
                if (seen[c]) {
                    break;
                }
                seen[c] = true;
                int length = j - i + 1;
                if (length > want) {
                    want = length;
                }
            }
        }
        int got = core.longestUniqueSubstring(text);
        if (got != want) {
            throw new AssertionError("trial " + trial + " got " + got + " want " + want);
        }
        if (got > n) {
            throw new AssertionError("trial " + trial + " length bound");
        }
        if (n > 0 && got < 1) {
            throw new AssertionError("trial " + trial + " non-positive length");
        }
    }
    }
}
