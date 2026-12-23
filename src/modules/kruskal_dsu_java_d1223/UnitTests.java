package com.igorkan.modules.kruskal_dsu_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.kruskalWeight(4, new int[]{0,1,2,0,1}, new int[]{1,2,3,3,3}, new long[]{4,2,1,9,5}) != 7L) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
