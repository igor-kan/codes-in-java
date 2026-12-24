package com.igorkan.modules.dijkstra_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        long[] d = c.shortest(4, 0, new int[]{0,0,2,1,2}, new int[]{1,2,1,3,3}, new long[]{4,1,2,1,5});
        if (d[1] != 3L || d[3] != 4L) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
