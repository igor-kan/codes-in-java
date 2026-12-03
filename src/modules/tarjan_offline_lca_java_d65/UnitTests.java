package com.igorkan.modules.tarjan_offline_lca_java_d65;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {1, 4}};
        Types.Query[] queries = {
            new Types.Query(3, 4),
            new Types.Query(3, 2),
            new Types.Query(1, 1),
            new Types.Query(4, 0),
        };
        Types.LcaAnswer[] answers = core.offlineLca(5, edges, queries);
        if (answers[0].lca() != 1 || answers[1].lca() != 0
                || answers[2].lca() != 1 || answers[3].lca() != 0) {
            throw new AssertionError("deterministic LCA mismatch");
        }
        int[][] forest = {{0, 1}, {2, 3}};
        Types.LcaAnswer[] split = core.offlineLca(4, forest, new Types.Query[] {new Types.Query(0, 3)});
        if (split[0] != null) {
            throw new AssertionError("cross-tree query must remain unanswered");
        }
        if (core.offlineLca(0, new int[0][0], new Types.Query[0]).length != 0) {
            throw new AssertionError("empty tree must yield no answers");
        }
        Invariants.ensure(true, "unit ok");
    }
}
