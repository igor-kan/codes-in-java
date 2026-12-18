package com.igorkan.modules.dsatur_graph_color_d71;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.ColorResult empty = core.dsaturColor(0, new int[0][]);
    if (empty.colorCount() != 0 || empty.colors().length != 0) {
        throw new AssertionError("empty graph " + empty);
    }
    Types.ColorResult edgeless = core.dsaturColor(3, new int[0][]);
    if (edgeless.colorCount() != 1) {
        throw new AssertionError("edgeless count " + edgeless.colorCount());
    }
    for (int c : edgeless.colors()) {
        if (c != 0) {
            throw new AssertionError("edgeless colors " + Arrays.toString(edgeless.colors()));
        }
    }
    Types.ColorResult complete = core.dsaturColor(4, new int[][]{
        {0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3},
    });
    if (complete.colorCount() != 4 || !Arrays.equals(complete.colors(), new int[]{0, 1, 2, 3})) {
        throw new AssertionError("complete graph " + complete);
    }
    int[][] cycleEdges = {{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}};
    Types.ColorResult cycle = core.dsaturColor(5, cycleEdges);
    if (cycle.colorCount() != 3) {
        throw new AssertionError("cycle count " + cycle.colorCount());
    }
    for (int[] e : cycleEdges) {
        if (cycle.colors()[e[0]] == cycle.colors()[e[1]]) {
            throw new AssertionError("cycle invalid coloring " + Arrays.toString(cycle.colors()));
        }
    }
    Types.ColorResult path = core.dsaturColor(3, new int[][]{{0, 1}, {1, 2}});
    if (path.colorCount() != 2 || path.colors()[0] != path.colors()[2]) {
        throw new AssertionError("path coloring " + path);
    }
    Types.ColorResult star = core.dsaturColor(4, new int[][]{{0, 1}, {0, 2}, {0, 3}});
    if (star.colorCount() != 2) {
        throw new AssertionError("star coloring " + star);
    }
        Invariants.ensure(true, "unit ok");
    }
}
