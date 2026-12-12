package com.igorkan.modules.longest_unique_substring_d70;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    if (core.longestUniqueSubstring("abcabcbb") != 3) {
        throw new AssertionError("abcabcbb");
    }
    if (core.longestUniqueSubstring("bbbbb") != 1) {
        throw new AssertionError("bbbbb");
    }
    if (core.longestUniqueSubstring("pwwkew") != 3) {
        throw new AssertionError("pwwkew");
    }
    if (core.longestUniqueSubstring("") != 0) {
        throw new AssertionError("empty");
    }
    if (core.longestUniqueSubstring("abcdef") != 6) {
        throw new AssertionError("all distinct");
    }
    if (core.longestUniqueSubstring("abba") != 2) {
        throw new AssertionError("abba");
    }
    if (core.longestUniqueSubstring("tmmzuxt") != 5) {
        throw new AssertionError("tmmzuxt");
    }
    if (core.longestUniqueSubstring("dvdf") != 3) {
        throw new AssertionError("dvdf");
    }
        Invariants.ensure(true, "unit ok");
    }
}
