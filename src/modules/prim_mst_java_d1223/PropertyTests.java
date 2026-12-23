package com.igorkan.modules.prim_mst_java_d1223;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        if (c.mstWeight(3, new int[]{0,1,0}, new int[]{1,2,2}, new long[]{4,4,4}) != 8L) throw new AssertionError();
    }
}
