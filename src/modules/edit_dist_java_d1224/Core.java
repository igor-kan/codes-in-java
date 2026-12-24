package com.igorkan.modules.edit_dist_java_d1224;

import java.util.*;

public final class Core implements Contract {
    @Override public int editDistance(String a, String b) {
        int n = a.length(), m = b.length();
        int[] prev = new int[m + 1];
        for (int j = 0; j <= m; ++j) prev[j] = j;
        for (int i = 1; i <= n; ++i) {
            int[] curr = new int[m + 1];
            curr[0] = i;
            for (int j = 1; j <= m; ++j) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                curr[j] = Math.min(Math.min(curr[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost);
            }
            prev = curr;
        }
        return prev[m];
    }
}
