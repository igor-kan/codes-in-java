package com.igorkan.modules.reservoir_sampling_java_d64;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        class ReservoirRef {
        int[] sample(int streamSize, int k, long seed) {
            int take = Math.min(k, streamSize);
            int[] reservoir = new int[take];
            for (int i = 0; i < take; i++) {
                reservoir[i] = i;
            }
            long state = seed;
            for (int i = take; i < streamSize; i++) {
                state = state * 6364136223846793005L + 1442695040888963407L;
                long slot = (state >>> 1) % (i + 1L);
                if (slot < take) {
                    reservoir[(int) slot] = i;
                }
            }
            return reservoir;
        }
    }
    Core core = new Core();
    ReservoirRef reference = new ReservoirRef();
    for (int trial = 0; trial < 12; trial++) {
        int size = 6 + trial * 3;
        int wanted = 1 + (trial % 5);
        long trialSeed = 0x1000_0000L + trial * 104729L;
        Types.SampleAudit audit = core.sample(size, wanted, trialSeed);
        if (!java.util.Arrays.equals(audit.indices(), reference.sample(size, wanted, trialSeed))) {
            throw new AssertionError("trial " + trial + " differs from reference");
        }
    }
    int trials = 800;
    int stream = 10;
    int take = 3;
    int[] frequencies = new int[stream];
    java.util.Random seeds = new java.util.Random(20260101L);
    for (int trial = 0; trial < trials; trial++) {
        Types.SampleAudit audit = core.sample(stream, take, seeds.nextLong());
        if (audit.reservoirSize() != take || audit.indices().length != take) {
            throw new AssertionError("trial " + trial + " wrong sample size");
        }
        boolean[] seen = new boolean[stream];
        for (int value : audit.indices()) {
            if (value < 0 || value >= stream || seen[value]) {
                throw new AssertionError("trial " + trial + " invalid sample index");
            }
            seen[value] = true;
            frequencies[value]++;
        }
    }
    int total = trials * take;
    for (int value = 0; value < stream; value++) {
        if (frequencies[value] < total / 10 - 120 || frequencies[value] > total / 10 + 120) {
            throw new AssertionError("index " + value + " frequency " + frequencies[value]);
        }
    }
    Types.SampleAudit oversize = core.sample(4, 9, 42L);
    if (!java.util.Arrays.equals(oversize.indices(), new int[] {0, 1, 2, 3})) {
        throw new AssertionError("oversized k must return all positions");
    }
    }
}
