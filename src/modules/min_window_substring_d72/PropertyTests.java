package com.igorkan.modules.min_window_substring_d72;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 720500L;
    String alphabet = "abc";
    for (int trial = 0; trial < 160; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int n = (int) ((seed >>> 1) % 12L);
        StringBuilder sourceBuilder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            sourceBuilder.append(alphabet.charAt((int) ((seed >>> 1) % 3L)));
        }
        String source = sourceBuilder.toString();
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int m = 1 + (int) ((seed >>> 1) % 3L);
        StringBuilder targetBuilder = new StringBuilder();
        for (int i = 0; i < m; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            targetBuilder.append(alphabet.charAt((int) ((seed >>> 1) % 3L)));
        }
        String target = targetBuilder.toString();
        int[] targetCounts = new int[3];
        for (int i = 0; i < target.length(); i++) {
            targetCounts[target.charAt(i) - 'a']++;
        }
        int wantLength = Integer.MAX_VALUE;
        for (int l = 0; l < source.length(); l++) {
            for (int r = l; r < source.length(); r++) {
                int[] counts = new int[3];
                for (int k = l; k <= r; k++) {
                    counts[source.charAt(k) - 'a']++;
                }
                boolean ok = true;
                for (int c = 0; c < 3; c++) {
                    if (counts[c] < targetCounts[c]) {
                        ok = false;
                        break;
                    }
                }
                if (ok && r - l + 1 < wantLength) {
                    wantLength = r - l + 1;
                }
            }
        }
        Types.WindowResult got = core.minWindow(source, target);
        if (wantLength == Integer.MAX_VALUE) {
            if (!got.window().isEmpty() || got.start() != -1 || got.length() != 0) {
                throw new AssertionError("trial " + trial + " expected impossible");
            }
            continue;
        }
        if (got.length() != wantLength) {
            throw new AssertionError("trial " + trial + " got length " + got.length() + " want " + wantLength);
        }
        if (got.start() < 0 || got.start() + got.length() > source.length()) {
            throw new AssertionError("trial " + trial + " invalid window bounds");
        }
        if (!source.substring(got.start(), got.start() + got.length()).equals(got.window())) {
            throw new AssertionError("trial " + trial + " window text mismatch");
        }
        int[] gotCounts = new int[3];
        for (int i = 0; i < got.window().length(); i++) {
            gotCounts[got.window().charAt(i) - 'a']++;
        }
        for (int c = 0; c < 3; c++) {
            if (gotCounts[c] < targetCounts[c]) {
                throw new AssertionError("trial " + trial + " missing target character");
            }
        }
    }
    }
}
