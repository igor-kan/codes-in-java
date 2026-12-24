package com.igorkan.modules.toposort_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (!Arrays.equals(c.topoOrder(4, new int[]{2,0,1}, new int[]{3,3,2}), new int[]{0,1,2,3})) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
