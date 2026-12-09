package com.igorkan.modules.floyd_cycle_detect_java_d68;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.CycleReport three = core.detect(new int[]{1, 2, 0});
    if (!three.hasCycle() || three.mu() != 0 || three.lambda() != 3) {
        throw new AssertionError("three cycle " + three.mu() + "/" + three.lambda());
    }
    Types.CycleReport tail = core.detect(new int[]{1, 2, 3, 2});
    if (!tail.hasCycle() || tail.mu() != 2 || tail.lambda() != 2) {
        throw new AssertionError("tail cycle " + tail.mu() + "/" + tail.lambda());
    }
    Types.CycleReport self = core.detect(new int[]{0});
    if (!self.hasCycle() || self.mu() != 0 || self.lambda() != 1) {
        throw new AssertionError("self loop");
    }
    Types.CycleReport pair = core.detect(new int[]{1, 0});
    if (!pair.hasCycle() || pair.mu() != 0 || pair.lambda() != 2) {
        throw new AssertionError("pair loop");
    }
    Types.CycleReport empty = core.detect(new int[0]);
    if (empty.hasCycle() || empty.mu() != 0 || empty.lambda() != 0) {
        throw new AssertionError("empty mapping");
    }
        Invariants.ensure(true, "unit ok");
    }
}
