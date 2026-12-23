package com.igorkan.modules.lcs_diff_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.lcs("ABCBDAB", "BDCABA").length() != 4) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
