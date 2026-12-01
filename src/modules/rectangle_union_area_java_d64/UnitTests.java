package com.igorkan.modules.rectangle_union_area_java_d64;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        java.util.List<Types.Rect> overlapping = java.util.List.of(
            new Types.Rect(0, 0, 2, 2),
            new Types.Rect(1, 1, 3, 3)
        );
        Types.UnionArea joined = core.unionArea(overlapping);
        if (joined.area() != 7L || joined.rectangles() != 2) {
            throw new AssertionError("overlap union " + joined);
        }
        java.util.List<Types.Rect> disjoint = java.util.List.of(
            new Types.Rect(0, 0, 1, 1),
            new Types.Rect(2, 2, 3, 3)
        );
        if (core.unionArea(disjoint).area() != 2L) {
            throw new AssertionError("disjoint union failed");
        }
        java.util.List<Types.Rect> contained = java.util.List.of(
            new Types.Rect(0, 0, 4, 4),
            new Types.Rect(1, 1, 2, 2)
        );
        if (core.unionArea(contained).area() != 16L) {
            throw new AssertionError("containment union failed");
        }
        if (core.unionArea(java.util.List.of()).area() != 0L) {
            throw new AssertionError("empty union must be zero");
        }
        boolean threw = false;
        try {
            core.unionArea(java.util.List.of(new Types.Rect(3, 0, 1, 2)));
        } catch (Errors.ModuleException expected) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("degenerate rectangle must fail");
        }
        Invariants.ensure(true, "unit ok");
    }
}
