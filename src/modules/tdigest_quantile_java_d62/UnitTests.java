package com.igorkan.modules.tdigest_quantile_java_d62;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core d = new Core(100.0);
        for (int i = 1; i <= 1000; i++) {
            d.add(i);
        }
        if (d.count() != 1000 || d.min() != 1.0 || d.max() != 1000.0) {
            throw new AssertionError("summary " + d.summary());
        }
        double median = d.quantile(0.5);
        if (Math.abs(median - 500.0) > 30.0) throw new AssertionError("median " + median);
        double prev = d.quantile(0.0);
        for (int step = 1; step <= 20; step++) {
            double v = d.quantile(step / 20.0);
            if (v < prev) throw new AssertionError("non-monotone quantile");
            if (v < d.min() || v > d.max()) throw new AssertionError("quantile outside bounds");
            prev = v;
        }
        if (d.quantile(0.0) != 1.0 || d.quantile(1.0) != 1000.0) {
            throw new AssertionError("extreme quantiles");
        }
        if (!Double.isNaN(new Core(50.0).quantile(0.5))) {
            throw new AssertionError("empty digest must yield NaN");
        }
        Core single = new Core(50.0);
        for (int i = 0; i < 25; i++) {
            single.add(7.0);
        }
        for (int step = 1; step < 10; step++) {
            if (single.quantile(step / 10.0) != 7.0) {
                throw new AssertionError("constant digest drifted");
            }
        }
        if (single.summary().bins() > 25) throw new AssertionError("unexpected bins");
        Invariants.ensure(true, "unit ok");
    }
}
