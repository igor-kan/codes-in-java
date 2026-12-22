package com.igorkan.modules.running_median_two_heaps_d72;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.MedianSeries rising = core.runningMedians(new int[]{1, 2, 3, 4, 5});
    double[] wantRising = {1.0, 1.5, 2.0, 2.5, 3.0};
    if (rising.medians().length != 5 || !Arrays.equals(rising.medians(), wantRising)) {
        throw new AssertionError("rising medians " + Arrays.toString(rising.medians()));
    }
    Types.MedianSeries mixed = core.runningMedians(new int[]{5, 15, 1, 3});
    double[] wantMixed = {5.0, 10.0, 5.0, 4.0};
    if (!Arrays.equals(mixed.medians(), wantMixed)) {
        throw new AssertionError("mixed medians " + Arrays.toString(mixed.medians()));
    }
    Types.MedianSeries negative = core.runningMedians(new int[]{-3, -1, -2});
    double[] wantNegative = {-3.0, -2.0, -2.0};
    if (!Arrays.equals(negative.medians(), wantNegative)) {
        throw new AssertionError("negative medians " + Arrays.toString(negative.medians()));
    }
    Types.MedianSeries single = core.runningMedians(new int[]{42});
    if (single.medians().length != 1 || single.medians()[0] != 42.0) {
        throw new AssertionError("single median " + Arrays.toString(single.medians()));
    }
    Types.MedianSeries empty = core.runningMedians(new int[0]);
    if (empty.medians().length != 0) {
        throw new AssertionError("empty medians");
    }
    Types.MedianSeries duplicates = core.runningMedians(new int[]{7, 7, 7});
    double[] wantDuplicates = {7.0, 7.0, 7.0};
    if (!Arrays.equals(duplicates.medians(), wantDuplicates)) {
        throw new AssertionError("duplicate medians " + Arrays.toString(duplicates.medians()));
    }
        Invariants.ensure(true, "unit ok");
    }
}
