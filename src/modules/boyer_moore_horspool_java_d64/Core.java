package com.igorkan.modules.boyer_moore_horspool_java_d64;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.SearchResult search(String text, String pattern) {
        if (text == null || pattern == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "text and pattern are required");
        }
        int n = text.length();
        int m = pattern.length();
        if (m == 0) {
            return new Types.SearchResult(0, 0);
        }
        int[] shift = new int[256];
        java.util.Arrays.fill(shift, m);
        for (int i = 0; i < m - 1; i++) {
            shift[pattern.charAt(i) & 0xFF] = m - 1 - i;
        }
        int comparisons = 0;
        int start = 0;
        while (start <= n - m) {
            int j = m - 1;
            while (j >= 0) {
                comparisons++;
                if (text.charAt(start + j) != pattern.charAt(j)) {
                    break;
                }
                j--;
            }
            if (j < 0) {
                return new Types.SearchResult(start, comparisons);
            }
            int step = shift[text.charAt(start + m - 1) & 0xFF];
            if (step < 1) {
                step = 1;
            }
            start += step;
        }
        return new Types.SearchResult(-1, comparisons);
    }
}
