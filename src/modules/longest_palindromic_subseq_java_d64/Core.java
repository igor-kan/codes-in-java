package com.igorkan.modules.longest_palindromic_subseq_java_d64;

import java.util.*;

public final class Core implements Contract {
    @Override
    public Types.LpsResult longestPalindromeSubsequence(String text) {
        if (text == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "text required");
        }
        int n = text.length();
        if (n == 0) {
            return new Types.LpsResult(0, "");
        }
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }
        for (int length = 2; length <= n; length++) {
            for (int i = 0; i + length - 1 < n; i++) {
                int j = i + length - 1;
                if (text.charAt(i) == text.charAt(j)) {
                    int inner = (i + 1 <= j - 1) ? dp[i + 1][j - 1] : 0;
                    dp[i][j] = inner + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        StringBuilder left = new StringBuilder();
        StringBuilder right = new StringBuilder();
        int i = 0;
        int j = n - 1;
        while (i <= j) {
            if (i == j) {
                left.append(text.charAt(i));
                break;
            }
            if (text.charAt(i) == text.charAt(j)) {
                left.append(text.charAt(i));
                right.append(text.charAt(j));
                i++;
                j--;
            } else if (dp[i + 1][j] >= dp[i][j - 1]) {
                i++;
            } else {
                j--;
            }
        }
        left.append(right.reverse());
        return new Types.LpsResult(dp[0][n - 1], left.toString());
    }
}
