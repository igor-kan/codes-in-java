package com.igorkan.modules.liang_barsky_clip_java_d66;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    double near = 1e-9;
    Types.ClipSegment interior = core.clip(0.0, 0.0, 10.0, 10.0,
        new Types.ClipPoint(2.0, 3.0), new Types.ClipPoint(8.0, 9.0));
    if (interior == null || Math.abs(interior.start().x() - 2.0) > near
            || Math.abs(interior.start().y() - 3.0) > near
            || Math.abs(interior.end().x() - 8.0) > near
            || Math.abs(interior.end().y() - 9.0) > near) {
        throw new AssertionError("interior segment");
    }
    Types.ClipSegment crossing = core.clip(0.0, 0.0, 10.0, 10.0,
        new Types.ClipPoint(-5.0, 5.0), new Types.ClipPoint(15.0, 5.0));
    if (crossing == null || Math.abs(crossing.start().x()) > near
            || Math.abs(crossing.end().x() - 10.0) > near) {
        throw new AssertionError("crossing segment");
    }
    Types.ClipSegment diagonal = core.clip(0.0, 0.0, 10.0, 10.0,
        new Types.ClipPoint(-1.0, -1.0), new Types.ClipPoint(11.0, 11.0));
    if (diagonal == null || Math.abs(diagonal.start().x()) > near
            || Math.abs(diagonal.end().x() - 10.0) > near
            || Math.abs(diagonal.start().y()) > near
            || Math.abs(diagonal.end().y() - 10.0) > near) {
        throw new AssertionError("diagonal segment");
    }
    Types.ClipSegment vertical = core.clip(0.0, 0.0, 10.0, 10.0,
        new Types.ClipPoint(5.0, -5.0), new Types.ClipPoint(5.0, 15.0));
    if (vertical == null || Math.abs(vertical.start().y()) > near
            || Math.abs(vertical.end().y() - 10.0) > near) {
        throw new AssertionError("vertical segment");
    }
    if (core.clip(0.0, 0.0, 10.0, 10.0,
            new Types.ClipPoint(-10.0, -10.0), new Types.ClipPoint(-5.0, -5.0)) != null) {
        throw new AssertionError("outside segment");
    }
    if (core.clip(0.0, 0.0, 10.0, 10.0,
            new Types.ClipPoint(20.0, 5.0), new Types.ClipPoint(20.0, 5.0)) != null) {
        throw new AssertionError("outside point");
    }
    Types.ClipSegment point = core.clip(0.0, 0.0, 10.0, 10.0,
        new Types.ClipPoint(4.0, 4.0), new Types.ClipPoint(4.0, 4.0));
    if (point == null || Math.abs(point.start().x() - 4.0) > near || Math.abs(point.end().y() - 4.0) > near) {
        throw new AssertionError("interior point");
    }
    if (core.clip(5.0, 0.0, 2.0, 10.0,
            new Types.ClipPoint(1.0, 1.0), new Types.ClipPoint(3.0, 3.0)) != null) {
        throw new AssertionError("inverted rectangle");
    }
        Invariants.ensure(true, "unit ok");
    }
}
