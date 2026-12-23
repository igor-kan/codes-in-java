package com.igorkan.modules.lis_patience_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.lisLength(new int[]{10, 9, 2, 5, 3, 7, 101, 18}) != 4) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
