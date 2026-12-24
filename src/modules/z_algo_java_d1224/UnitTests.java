package com.igorkan.modules.z_algo_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.countPattern("ababcababa", "aba") != 3) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
