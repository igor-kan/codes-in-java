package com.igorkan.modules.prim_mst_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        long w = c.mstWeight(4, new int[]{0,0,1,2,0}, new int[]{1,2,2,3,3}, new long[]{1,5,2,3,10});
        if (w != 6L) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
