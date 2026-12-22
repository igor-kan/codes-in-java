package com.igorkan.modules.coin_game_minimax_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.CoinGameResult classic = core.optimalPlay(new int[]{8, 15, 3, 7});
    if (classic.firstScore() != 22L || classic.secondScore() != 11L) {
        throw new AssertionError("classic game " + classic);
    }
    Types.CoinGameResult odd = core.optimalPlay(new int[]{1, 5, 2});
    if (odd.firstScore() != 3L || odd.secondScore() != 5L) {
        throw new AssertionError("odd game " + odd);
    }
    Types.CoinGameResult one = core.optimalPlay(new int[]{5});
    if (one.firstScore() != 5L || one.secondScore() != 0L) {
        throw new AssertionError("single coin " + one);
    }
    Types.CoinGameResult pair = core.optimalPlay(new int[]{1, 1});
    if (pair.firstScore() != 1L || pair.secondScore() != 1L) {
        throw new AssertionError("equal pair " + pair);
    }
    Types.CoinGameResult empty = core.optimalPlay(new int[0]);
    if (empty.firstScore() != 0L || empty.secondScore() != 0L) {
        throw new AssertionError("empty game " + empty);
    }
    Types.CoinGameResult zeros = core.optimalPlay(new int[]{0, 0, 0, 0});
    if (zeros.firstScore() != 0L || zeros.secondScore() != 0L) {
        throw new AssertionError("zero game " + zeros);
    }
    Types.CoinGameResult four = core.optimalPlay(new int[]{20, 30, 2, 2, 2, 10});
    if (four.firstScore() + four.secondScore() != 66L) {
        throw new AssertionError("sum game " + four);
    }
        Invariants.ensure(true, "unit ok");
    }
}
