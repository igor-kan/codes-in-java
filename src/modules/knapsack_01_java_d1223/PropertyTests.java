package com.igorkan.modules.knapsack_01_java_d1223;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        if (c.maxValue(0, new int[]{1,2}, new long[]{10,20}) != 0L) throw new AssertionError();
    }
}
