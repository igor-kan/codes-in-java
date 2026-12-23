package com.igorkan.modules.kmp_search_java_d1223;

import java.util.*;

public final class Core implements Contract {
    @Override public int countMatches(String text, String pat) {
        int m = pat.length();
        if (m == 0) return 0;
        int[] pi = new int[m];
        for (int i = 1; i < m; ++i) {
            int j = pi[i - 1];
            while (j > 0 && pat.charAt(i) != pat.charAt(j)) j = pi[j - 1];
            if (pat.charAt(i) == pat.charAt(j)) j++;
            pi[i] = j;
        }
        int hits = 0, j = 0;
        for (int i = 0; i < text.length(); ++i) {
            while (j > 0 && text.charAt(i) != pat.charAt(j)) j = pi[j - 1];
            if (text.charAt(i) == pat.charAt(j)) j++;
            if (j == m) { hits++; j = pi[j - 1]; }
        }
        return hits;
    }
}
