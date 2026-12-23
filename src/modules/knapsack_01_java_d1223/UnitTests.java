package com.igorkan.modules.knapsack_01_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.maxValue(5, new int[]{1,2,3,4}, new long[]{10,15,40,50}) != 60L) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
