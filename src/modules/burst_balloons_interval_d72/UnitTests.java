package com.igorkan.modules.burst_balloons_interval_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.BurstResult classic = core.maxBurst(new int[]{3, 1, 5, 8});
    if (classic.maxCoins() != 167L || classic.balloonCount() != 4) {
        throw new AssertionError("classic burst " + classic);
    }
    Types.BurstResult pair = core.maxBurst(new int[]{1, 5});
    if (pair.maxCoins() != 10L || pair.balloonCount() != 2) {
        throw new AssertionError("pair burst " + pair);
    }
    Types.BurstResult single = core.maxBurst(new int[]{7});
    if (single.maxCoins() != 7L || single.balloonCount() != 1) {
        throw new AssertionError("single burst " + single);
    }
    Types.BurstResult triple = core.maxBurst(new int[]{1, 1, 1});
    if (triple.maxCoins() != 3L) {
        throw new AssertionError("triple ones " + triple);
    }
    Types.BurstResult zero = core.maxBurst(new int[]{0, 0, 0});
    if (zero.maxCoins() != 0L) {
        throw new AssertionError("zero balloons " + zero);
    }
    Types.BurstResult empty = core.maxBurst(new int[0]);
    if (empty.maxCoins() != 0L || empty.balloonCount() != 0) {
        throw new AssertionError("empty burst " + empty);
    }
    Types.BurstResult twoZero = core.maxBurst(new int[]{0, 5});
    if (twoZero.maxCoins() != 5L) {
        throw new AssertionError("zero-five burst " + twoZero);
    }
        Invariants.ensure(true, "unit ok");
    }
}
