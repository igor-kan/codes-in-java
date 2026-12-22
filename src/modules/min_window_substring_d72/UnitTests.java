package com.igorkan.modules.min_window_substring_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.WindowResult classic = core.minWindow("ADOBECODEBANC", "ABC");
    if (!classic.window().equals("BANC") || classic.start() != 9 || classic.length() != 4) {
        throw new AssertionError("classic window " + classic);
    }
    Types.WindowResult exact = core.minWindow("a", "a");
    if (!exact.window().equals("a") || exact.start() != 0 || exact.length() != 1) {
        throw new AssertionError("exact window " + exact);
    }
    Types.WindowResult impossible = core.minWindow("a", "aa");
    if (!impossible.window().isEmpty() || impossible.start() != -1 || impossible.length() != 0) {
        throw new AssertionError("impossible window " + impossible);
    }
    Types.WindowResult emptyTarget = core.minWindow("abc", "");
    if (!emptyTarget.window().isEmpty() || emptyTarget.start() != 0 || emptyTarget.length() != 0) {
        throw new AssertionError("empty target " + emptyTarget);
    }
    Types.WindowResult duplicate = core.minWindow("aaflslflsldkalskaaa", "aaa");
    if (!duplicate.window().equals("aaa") || duplicate.length() != 3) {
        throw new AssertionError("duplicate target " + duplicate);
    }
    Types.WindowResult tie = core.minWindow("abba", "ab");
    if (tie.length() != 2 || !tie.window().equals("ab") && !tie.window().equals("ba")) {
        throw new AssertionError("tie window " + tie);
    }
        Invariants.ensure(true, "unit ok");
    }
}
