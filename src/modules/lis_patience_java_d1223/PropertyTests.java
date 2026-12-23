package com.igorkan.modules.lis_patience_java_d1223;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        if (c.lisLength(new int[]{5, 4, 3, 2, 1}) != 1 || c.lisLength(new int[]{1, 2, 3, 4}) != 4) throw new AssertionError();
    }
}
