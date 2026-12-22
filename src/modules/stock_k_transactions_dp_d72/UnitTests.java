package com.igorkan.modules.stock_k_transactions_dp_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.ProfitResult two = core.maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4}, 2);
    if (two.maxProfit() != 6L || two.requestedK() != 2) {
        throw new AssertionError("classic two " + two);
    }
    Types.ProfitResult rising = core.maxProfit(new int[]{1, 2, 3, 4, 5}, 2);
    if (rising.maxProfit() != 4L) {
        throw new AssertionError("rising " + rising);
    }
    Types.ProfitResult falling = core.maxProfit(new int[]{7, 6, 4, 3, 1}, 2);
    if (falling.maxProfit() != 0L) {
        throw new AssertionError("falling " + falling);
    }
    Types.ProfitResult one = core.maxProfit(new int[]{7, 1, 5, 3, 6, 4}, 1);
    if (one.maxProfit() != 5L) {
        throw new AssertionError("one transaction " + one);
    }
    Types.ProfitResult zeroK = core.maxProfit(new int[]{1, 5, 2, 8}, 0);
    if (zeroK.maxProfit() != 0L) {
        throw new AssertionError("zero k " + zeroK);
    }
    Types.ProfitResult shortArray = core.maxProfit(new int[]{9}, 3);
    if (shortArray.maxProfit() != 0L) {
        throw new AssertionError("short array " + shortArray);
    }
    Types.ProfitResult many = core.maxProfit(new int[]{5, 1, 4, 2, 7, 3, 9}, 10);
    if (many.maxProfit() != 14L) {
        throw new AssertionError("many transactions " + many);
    }
        Invariants.ensure(true, "unit ok");
    }
}
