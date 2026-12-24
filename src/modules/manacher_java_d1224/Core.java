package com.igorkan.modules.manacher_java_d1224;

import java.util.*;

public final class Core implements Contract {
    @Override public int longestPalindromeLen(String s) {
        int n = s.length();
        if (n == 0) return 0;
        int[] d1 = new int[n], d2 = new int[n];
        int l = 0, r = -1, best = 1;
        for (int i = 0; i < n; ++i) {
            int k = (i > r) ? 1 : Math.min(d1[l + r - i], r - i + 1);
            while (0 <= i - k && i + k < n && s.charAt(i - k) == s.charAt(i + k)) k++;
            d1[i] = k--; best = Math.max(best, 2 * d1[i] - 1);
            if (i + k > r) { l = i - k; r = i + k; }
        }
        l = 0; r = -1;
        for (int i = 0; i < n; ++i) {
            int k = (i > r) ? 0 : Math.min(d2[l + r - i + 1], r - i + 1);
            while (0 <= i - k - 1 && i + k < n && s.charAt(i - k - 1) == s.charAt(i + k)) k++;
            d2[i] = k--; best = Math.max(best, 2 * d2[i]);
            if (i + k > r) { l = i - k - 1; r = i + k; }
        }
        return best;
    }
}
