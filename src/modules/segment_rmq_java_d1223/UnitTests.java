package com.igorkan.modules.segment_rmq_java_d1223;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        c.init(new long[]{5, 2, 8, 1, 9, 3});
        if (c.queryMin(0, 3) != 2L || c.queryMin(2, 6) != 1L) throw new AssertionError();
        c.update(3, 10L);
        if (c.queryMin(2, 6) != 3L) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
