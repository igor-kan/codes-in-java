package com.igorkan.modules.manacher_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.longestPalindromeLen("racecar") != 7 || c.longestPalindromeLen("cbbd") != 2) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
