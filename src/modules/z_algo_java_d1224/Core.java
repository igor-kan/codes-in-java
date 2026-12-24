package com.igorkan.modules.z_algo_java_d1224;

import java.util.*;

public final class Core implements Contract {
    @Override public int countPattern(String text, String pat) {
        int m = pat.length();
        if (m == 0) return 0;
        String s = pat + "#" + text;
        int n = s.length();
        int[] z = new int[n];
        int l = 0, r = 0, hits = 0;
        for (int i = 1; i < n; ++i) {
            if (i <= r) z[i] = Math.min(r - i + 1, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > r) { l = i; r = i + z[i] - 1; }
            if (i > m && z[i] == m) hits++;
        }
        return hits;
    }
}
