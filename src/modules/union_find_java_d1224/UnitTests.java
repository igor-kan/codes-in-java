package com.igorkan.modules.union_find_java_d1224;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core d = new Core(); d.init(5);
        if (!d.union(0, 1) || !d.union(1, 2) || !d.connected(0, 2) || d.components() != 3) throw new AssertionError();
        Invariants.ensure(true, "unit ok");
    }
}
