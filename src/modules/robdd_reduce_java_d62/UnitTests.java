package com.igorkan.modules.robdd_reduce_java_d62;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core r = new Core(3);
        int x0 = r.variable(0);
        int x1 = r.variable(1);
        int x2 = r.variable(2);
        int partial = r.and(x0, x1);
        int all = r.and(partial, x2);
        if (r.satCount(all) != 1L) throw new AssertionError("conjunction count");
        if (!r.evaluate(all, new boolean[] {true, true, true})) {
            throw new AssertionError("conjunction rejected true assignment");
        }
        if (r.evaluate(all, new boolean[] {true, false, true})) {
            throw new AssertionError("conjunction accepted false assignment");
        }
        int nx0 = r.not(x0);
        if (r.or(x0, nx0) != Types.BDD_TRUE) throw new AssertionError("excluded middle");
        if (r.and(x0, nx0) != Types.BDD_FALSE) throw new AssertionError("contradiction");
        int tail = r.xor(x1, x2);
        int parity = r.xor(x0, tail);
        if (r.satCount(parity) != 4L) throw new AssertionError("parity count");
        if (r.satCount(r.or(x0, x1)) != 6L) throw new AssertionError("disjunction count");
        int lhs = r.and(x0, x1);
        int nx1 = r.not(x1);
        int rhs = r.not(r.or(nx0, nx1));
        if (lhs != rhs) throw new AssertionError("De Morgan forms differ");
        for (int mask = 0; mask < 8; mask++) {
            boolean[] assignment = {(mask & 1) != 0, (mask & 2) != 0, (mask & 4) != 0};
            if (r.evaluate(lhs, assignment) != r.evaluate(rhs, assignment)) {
                throw new AssertionError("De Morgan mismatch at " + mask);
            }
        }
        if (r.variable(9) != Types.BDD_FALSE) throw new AssertionError("out-of-range variable");
        if (r.stats().vars() != 3 || r.nodeCount() < 2) throw new AssertionError("stats");
        Invariants.ensure(true, "unit ok");
    }
}
