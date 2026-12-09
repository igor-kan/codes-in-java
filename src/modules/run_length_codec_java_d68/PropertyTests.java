package com.igorkan.modules.run_length_codec_java_d68;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
    long seed = 4242001L;
    char[] alphabet = {'a', 'b', 'c', 'd'};
    for (int trial = 0; trial < 300; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int length = (int) ((seed >>> 1) % 21L);
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            chars[i] = alphabet[(int) ((seed >>> 1) % alphabet.length)];
        }
        String text = new String(chars);
        Types.Run[] runs = core.encode(text);
        String back = core.decode(runs);
        if (!back.equals(text)) {
            throw new AssertionError("trial " + trial + " round trip");
        }
        int total = 0;
        for (int i = 0; i < runs.length; i++) {
            if (runs[i].length() <= 0) {
                throw new AssertionError("trial " + trial + " nonpositive run");
            }
            if (i > 0 && runs[i - 1].symbol() == runs[i].symbol()) {
                throw new AssertionError("trial " + trial + " adjacent symbol");
            }
            total += runs[i].length();
        }
        if (total != text.length()) {
            throw new AssertionError("trial " + trial + " length sum");
        }
    }
    }
}
