package com.igorkan.modules.sutherland_hodgman_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.PolyPoint[] box = {
        new Types.PolyPoint(0.0, 0.0), new Types.PolyPoint(10.0, 0.0),
        new Types.PolyPoint(10.0, 10.0), new Types.PolyPoint(0.0, 10.0),
    };
    Types.PolyResult same = core.clipPolygon(box, 0.0, 0.0, 10.0, 10.0);
    if (!same.inside() || same.vertices().length < 4
            || Math.abs(Core.polygonArea(same.vertices()) - 100.0) > 1e-9) {
        throw new AssertionError("identical box area " + Core.polygonArea(same.vertices()));
    }
    Types.PolyPoint[] inner = {
        new Types.PolyPoint(2.0, 2.0), new Types.PolyPoint(8.0, 2.0),
        new Types.PolyPoint(8.0, 8.0), new Types.PolyPoint(2.0, 8.0),
    };
    Types.PolyResult kept = core.clipPolygon(inner, 0.0, 0.0, 10.0, 10.0);
    if (!kept.inside() || kept.vertices().length < 4
            || Math.abs(Core.polygonArea(kept.vertices()) - 36.0) > 1e-9) {
        throw new AssertionError("inner square area " + Core.polygonArea(kept.vertices()));
    }
    Types.PolyPoint[] crossing = {
        new Types.PolyPoint(-5.0, -5.0), new Types.PolyPoint(5.0, -5.0),
        new Types.PolyPoint(5.0, 5.0), new Types.PolyPoint(-5.0, 5.0),
    };
    Types.PolyResult trimmed = core.clipPolygon(crossing, 0.0, 0.0, 10.0, 10.0);
    if (!trimmed.inside() || Math.abs(Core.polygonArea(trimmed.vertices()) - 25.0) > 1e-9) {
        throw new AssertionError("crossing square area " + Core.polygonArea(trimmed.vertices()));
    }
    for (Types.PolyPoint p : trimmed.vertices()) {
        if (p.x() < -1e-9 || p.x() > 10.0 + 1e-9 || p.y() < -1e-9 || p.y() > 10.0 + 1e-9) {
            throw new AssertionError("vertex escaped rectangle");
        }
    }
    Types.PolyPoint[] outside = {
        new Types.PolyPoint(20.0, 20.0), new Types.PolyPoint(30.0, 20.0),
        new Types.PolyPoint(30.0, 30.0),
    };
    Types.PolyResult gone = core.clipPolygon(outside, 0.0, 0.0, 10.0, 10.0);
    if (gone.inside() || gone.vertices().length != 0) {
        throw new AssertionError("outside polygon");
    }
    Types.PolyResult inverted = core.clipPolygon(box, 10.0, 0.0, 0.0, 10.0);
    if (inverted.inside() || inverted.vertices().length != 0) {
        throw new AssertionError("inverted rectangle");
    }
    Types.PolyResult empty = core.clipPolygon(new Types.PolyPoint[0], 0.0, 0.0, 10.0, 10.0);
    if (empty.inside() || empty.vertices().length != 0) {
        throw new AssertionError("empty polygon");
    }
        Invariants.ensure(true, "unit ok");
    }
}
