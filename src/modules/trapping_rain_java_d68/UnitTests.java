package com.igorkan.modules.trapping_rain_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.TrapReport classic = core.trapped(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1});
    if (classic.volume() != 6L || classic.columns() != 12) {
        throw new AssertionError("classic volume " + classic.volume());
    }
    Types.TrapReport valley = core.trapped(new int[]{3, 0, 2});
    if (valley.volume() != 2L) {
        throw new AssertionError("valley volume " + valley.volume());
    }
    Types.TrapReport rising = core.trapped(new int[]{1, 2, 3, 4, 5});
    if (rising.volume() != 0L) {
        throw new AssertionError("rising volume " + rising.volume());
    }
    Types.TrapReport falling = core.trapped(new int[]{5, 4, 3, 2, 1});
    if (falling.volume() != 0L) {
        throw new AssertionError("falling volume " + falling.volume());
    }
    Types.TrapReport empty = core.trapped(new int[0]);
    if (empty.volume() != 0L || empty.columns() != 0) {
        throw new AssertionError("empty skyline");
    }
    Types.TrapReport single = core.trapped(new int[]{7});
    if (single.volume() != 0L || single.columns() != 1) {
        throw new AssertionError("single column");
    }
        Invariants.ensure(true, "unit ok");
    }
}
