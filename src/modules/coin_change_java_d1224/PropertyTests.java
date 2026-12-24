package com.igorkan.modules.coin_change_java_d1224;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core c = new Core();
        if (c.minCoins(new int[]{2, 4}, 7) != -1 || c.minCoins(new int[]{1, 5}, 0) != 0) throw new AssertionError();
    }
}
