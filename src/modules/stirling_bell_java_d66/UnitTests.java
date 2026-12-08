package com.igorkan.modules.stirling_bell_java_d66;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    if (core.secondKind(4, 2) != 7L) {
        throw new AssertionError("S(4,2)");
    }
    if (core.secondKind(5, 3) != 25L) {
        throw new AssertionError("S(5,3)");
    }
    if (core.secondKind(6, 3) != 90L) {
        throw new AssertionError("S(6,3)");
    }
    if (core.secondKind(0, 0) != 1L) {
        throw new AssertionError("S(0,0)");
    }
    if (core.secondKind(3, 4) != 0L) {
        throw new AssertionError("S(3,4)");
    }
    if (core.firstKind(4, 2) != 11L) {
        throw new AssertionError("c(4,2)");
    }
    if (core.firstKind(5, 1) != 24L) {
        throw new AssertionError("c(5,1)");
    }
    if (core.firstKind(6, 3) != 225L) {
        throw new AssertionError("c(6,3)");
    }
    long[] bells = {1L, 1L, 2L, 5L, 15L, 52L, 203L};
    for (int n = 0; n < bells.length; n++) {
        if (core.bell(n) != bells[n]) {
            throw new AssertionError("B(" + n + ") = " + core.bell(n));
        }
    }
    Types.StirlingTriangle triangle = core.triangle(5);
    if (triangle.rows().length != 6) {
        throw new AssertionError("triangle size");
    }
    if (triangle.rows()[5].length != 6 || triangle.rows()[5][3] != 25L) {
        throw new AssertionError("triangle row");
    }
        Invariants.ensure(true, "unit ok");
    }
}
