package com.igorkan.modules.longest_unique_substring_d70;

import java.util.*;

public final class Core implements Contract {
    @Override
    public int longestUniqueSubstring(String text) {
        int[] last = new int[65536];
        Arrays.fill(last, -1);
        int best = 0;
        int start = 0;
        for (int i = 0; i < text.length(); i++) {
            int c = text.charAt(i);
            if (last[c] >= start) {
                start = last[c] + 1;
            }
            last[c] = i;
            int length = i - start + 1;
            if (length > best) {
                best = length;
            }
        }
        return best;
    }
}
