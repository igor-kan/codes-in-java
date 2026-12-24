package com.igorkan.modules.coin_change_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core c = new Core();
        if (c.minCoins(new int[]{1, 3, 4}, 6) != 2) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
