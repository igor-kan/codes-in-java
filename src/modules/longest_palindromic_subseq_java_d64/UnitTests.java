package com.igorkan.modules.longest_palindromic_subseq_java_d64;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        Types.LpsResult first = core.longestPalindromeSubsequence("bbbab");
        if (first.length() != 4 || !first.sequence().equals("bbbb")) {
            throw new AssertionError("bbbab result " + first);
        }
        Types.LpsResult second = core.longestPalindromeSubsequence("cbbd");
        if (second.length() != 2 || !second.sequence().equals("bb")) {
            throw new AssertionError("cbbd result " + second);
        }
        if (core.longestPalindromeSubsequence("").length() != 0) {
            throw new AssertionError("empty string must have zero length");
        }
        Types.LpsResult single = core.longestPalindromeSubsequence("a");
        if (single.length() != 1 || !single.sequence().equals("a")) {
            throw new AssertionError("single character result");
        }
        Types.LpsResult racecar = core.longestPalindromeSubsequence("racecar");
        if (racecar.length() != 7 || !racecar.sequence().equals("racecar")) {
            throw new AssertionError("racecar result " + racecar);
        }
        boolean threw = false;
        try {
            core.longestPalindromeSubsequence(null);
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("null input must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
