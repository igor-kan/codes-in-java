package com.igorkan.modules.dijkstra_java_d1224;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        long[] d = c.shortest(3, 0, new int[]{0}, new int[]{1}, new long[]{7});
        if (d[1] != 7L || d[2] < 1_000_000L) throw new AssertionError();
    }
}
