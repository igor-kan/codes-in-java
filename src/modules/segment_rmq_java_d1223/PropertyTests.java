package com.igorkan.modules.segment_rmq_java_d1223;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        c.init(new long[]{7, 4, 6, 2, 5});
        if (c.queryMin(0, 5) != 2L || c.queryMin(0, 2) != 4L) throw new AssertionError();
    }
}
