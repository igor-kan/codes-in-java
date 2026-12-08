package com.igorkan.modules.triangle_count_java_d67;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.TriangleReport full = core.countTriangles(4, new Types.GraphEdge[]{
        new Types.GraphEdge(0, 1), new Types.GraphEdge(0, 2), new Types.GraphEdge(0, 3),
        new Types.GraphEdge(1, 2), new Types.GraphEdge(1, 3), new Types.GraphEdge(2, 3),
    });
    if (full.total() != 4L) {
        throw new AssertionError("K4 triangles " + full.total());
    }
    for (long value : full.perNode()) {
        if (value != 3L) {
            throw new AssertionError("K4 per node " + value);
        }
    }
    Types.TriangleReport single = core.countTriangles(3, new Types.GraphEdge[]{
        new Types.GraphEdge(0, 1), new Types.GraphEdge(1, 2), new Types.GraphEdge(0, 2),
    });
    if (single.total() != 1L) {
        throw new AssertionError("single triangle " + single.total());
    }
    Types.TriangleReport path = core.countTriangles(3, new Types.GraphEdge[]{
        new Types.GraphEdge(0, 1), new Types.GraphEdge(1, 2),
    });
    if (path.total() != 0L) {
        throw new AssertionError("path triangles " + path.total());
    }
    Types.TriangleReport noisy = core.countTriangles(3, new Types.GraphEdge[]{
        new Types.GraphEdge(0, 1), new Types.GraphEdge(1, 0), new Types.GraphEdge(1, 2),
        new Types.GraphEdge(2, 2), new Types.GraphEdge(2, 0),
    });
    if (noisy.total() != 1L) {
        throw new AssertionError("noisy triangles " + noisy.total());
    }
    Types.TriangleReport empty = core.countTriangles(0, new Types.GraphEdge[0]);
    if (empty.total() != 0L || empty.perNode().length != 0) {
        throw new AssertionError("empty graph report");
    }
        Invariants.ensure(true, "unit ok");
    }
}
