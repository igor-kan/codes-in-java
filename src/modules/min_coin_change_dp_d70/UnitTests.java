package com.igorkan.modules.min_coin_change_dp_d70;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.CoinChangeResult classic = core.minCoins(new int[]{1, 2, 5}, 11);
    if (!classic.feasible() || classic.coins() != 3) {
        throw new AssertionError("classic " + classic);
    }
    Types.CoinChangeResult impossible = core.minCoins(new int[]{2}, 3);
    if (impossible.feasible() || impossible.coins() != 0) {
        throw new AssertionError("impossible " + impossible);
    }
    Types.CoinChangeResult zero = core.minCoins(new int[]{1}, 0);
    if (!zero.feasible() || zero.coins() != 0) {
        throw new AssertionError("zero " + zero);
    }
    if (core.minCoins(new int[]{2, 5}, 7).coins() != 2) {
        throw new AssertionError("two-coin amount");
    }
    if (core.minCoins(new int[]{5}, 5).coins() != 1) {
        throw new AssertionError("exact coin");
    }
    if (core.minCoins(new int[]{}, 4).feasible()) {
        throw new AssertionError("no coins");
    }
    if (core.minCoins(new int[]{1}, -3).feasible()) {
        throw new AssertionError("negative amount");
    }
        Invariants.ensure(true, "unit ok");
    }
}
