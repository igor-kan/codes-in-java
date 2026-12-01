package com.igorkan.modules.boyer_moore_horspool_java_d64;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 0x9e3779b97f4a7c15L;
    char[] alphabet = {'a', 'b', 'c', 'd'};
    for (int trial = 0; trial < 40; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int textLength = (int) ((seed >>> 5) % 40L);
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < textLength; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            text.append(alphabet[(int) ((seed >>> 11) % alphabet.length)]);
        }
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int patternLength = (int) ((seed >>> 7) % 7L);
        StringBuilder pattern = new StringBuilder();
        for (int i = 0; i < patternLength; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            pattern.append(alphabet[(int) ((seed >>> 13) % alphabet.length)]);
        }
        String haystack = text.toString();
        String needle = pattern.toString();
        Types.SearchResult result = core.search(haystack, needle);
        int expected = haystack.indexOf(needle);
        if (result.index() != expected) {
            throw new AssertionError("trial " + trial + " index " + result.index() + " != " + expected);
        }
        if (expected >= 0 && !haystack.startsWith(needle, expected)) {
            throw new AssertionError("trial " + trial + " false match");
        }
        if (!needle.isEmpty() && result.comparisons() <= 0) {
            throw new AssertionError("trial " + trial + " comparisons not counted");
        }
    }
    }
}
