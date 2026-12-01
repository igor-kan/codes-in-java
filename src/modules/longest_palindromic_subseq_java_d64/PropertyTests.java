package com.igorkan.modules.longest_palindromic_subseq_java_d64;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        class Reference {
        int lcs(String a, String b) {
            int n = a.length();
            int m = b.length();
            int[][] table = new int[n + 1][m + 1];
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= m; j++) {
                    if (a.charAt(i - 1) == b.charAt(j - 1)) {
                        table[i][j] = table[i - 1][j - 1] + 1;
                    } else {
                        table[i][j] = Math.max(table[i - 1][j], table[i][j - 1]);
                    }
                }
            }
            return table[n][m];
        }

        boolean isSubsequence(String sub, String full) {
            int cursor = 0;
            for (int i = 0; i < full.length() && cursor < sub.length(); i++) {
                if (sub.charAt(cursor) == full.charAt(i)) {
                    cursor++;
                }
            }
            return cursor == sub.length();
        }

        boolean isPalindrome(String value) {
            int i = 0;
            int j = value.length() - 1;
            while (i < j) {
                if (value.charAt(i) != value.charAt(j)) {
                    return false;
                }
                i++;
                j--;
            }
            return true;
        }
    }
    Core core = new Core();
    Reference reference = new Reference();
    long seed = 0x0f1e2d3c4b5a6978L;
    char[] alphabet = {'a', 'b', 'c'};
    for (int trial = 0; trial < 30; trial++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int length = (int) ((seed >>> 10) % 15L);
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            builder.append(alphabet[(int) ((seed >>> 17) % alphabet.length)]);
        }
        String text = builder.toString();
        String reversed = new StringBuilder(text).reverse().toString();
        int expected = reference.lcs(text, reversed);
        Types.LpsResult result = core.longestPalindromeSubsequence(text);
        if (result.length() != expected || result.sequence().length() != result.length()) {
            throw new AssertionError("trial " + trial + " length mismatch for " + text);
        }
        if (!reference.isPalindrome(result.sequence())) {
            throw new AssertionError("trial " + trial + " result is not a palindrome");
        }
        if (!reference.isSubsequence(result.sequence(), text)) {
            throw new AssertionError("trial " + trial + " result is not a subsequence");
        }
        if (result.length() < 0 || result.length() > text.length()) {
            throw new AssertionError("trial " + trial + " length out of range");
        }
    }
    }
}
