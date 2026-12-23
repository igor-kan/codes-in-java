package com.igorkan.modules.kmp_search_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.countMatches("abababa", "aba") != 3) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
