package com.igorkan.modules.tarjan_scc_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.countComponents(5, new int[]{0,1,2,1,3,4}, new int[]{1,2,0,3,4,3}) != 2) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
