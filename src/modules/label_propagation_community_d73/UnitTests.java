package com.igorkan.modules.label_propagation_community_d73;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
int[][] triangleEdges = {
    {0, 1}, {1,2}, {2,0},
    {3, 4}, {4,5}, {5,3}
};
Types.CommunityResult triangles = core.detect(6, triangleEdges, 50);
if (triangles.labels().length != 6 || triangles.distinctLabels() != 2) {
    throw new AssertionError("triangles labels=" + Arrays.toString(triangles.labels())
        + " distinct=" + triangles.distinctLabels());
}
if (triangles.labels()[0] != triangles.labels()[1]
    || triangles.labels()[1] != triangles.labels()[2]
    || triangles.labels()[3] != triangles.labels()[4]
    || triangles.labels()[4] != triangles.labels()[5]
    || triangles.labels()[0] == triangles.labels()[3]) {
    throw new AssertionError("triangle grouping " + Arrays.toString(triangles.labels()));
}
Types.CommunityResult path = core.detect(5, new int[][]{{0,1},{1,2},{2,3},{3,4}}, 50);
if (path.distinctLabels() != 1) {
    throw new AssertionError("path distinct " + path.distinctLabels());
}
for (int i = 1; i < path.labels().length; i++) {
    if (path.labels()[i] != path.labels()[0]) {
        throw new AssertionError("path labels " + Arrays.toString(path.labels()));
    }
}
Types.CommunityResult isolated = core.detect(4, new int[0][], 50);
if (isolated.distinctLabels() != 4 || isolated.iterations() != 0) {
    throw new AssertionError("isolated " + Arrays.toString(isolated.labels()));
}
for (int i = 0; i < 4; i++) {
    if (isolated.labels()[i] != i) {
        throw new AssertionError("isolated labels " + Arrays.toString(isolated.labels()));
    }
}
Types.CommunityResult empty = core.detect(0, new int[0][], 10);
if (empty.labels().length != 0 || empty.distinctLabels() != 0 || empty.iterations() != 0) {
    throw new AssertionError("empty result " + Arrays.toString(empty.labels()));
}
Types.CommunityResult nullEdges = core.detect(2, null, 10);
if (nullEdges.distinctLabels() != 2 || nullEdges.iterations() != 0) {
    throw new AssertionError("null edges " + Arrays.toString(nullEdges.labels()));
}
Types.CommunityResult invalidEdges = core.detect(2, new int[][]{{0,5}, {-1,1}, {0}}, 10);
if (invalidEdges.distinctLabels() != 2) {
    throw new AssertionError("invalid edges " + Arrays.toString(invalidEdges.labels()));
}
Types.CommunityResult capped = core.detect(3, new int[][]{{0,1},{1,2},{2,0}}, 0);
if (capped.iterations() != 0 || !Arrays.equals(capped.labels(), new int[]{0,1,2})) {
    throw new AssertionError("zero cap " + Arrays.toString(capped.labels()));
}
Types.CommunityResult single = core.detect(1, new int[0][], 20);
if (single.distinctLabels() != 1 || single.iterations() != 0) {
    throw new AssertionError("single node " + Arrays.toString(single.labels()));
}
Types.CommunityResult duplicateEdges = core.detect(2, new int[][]{{0,1},{1,0},{0,1}}, 30);
if (duplicateEdges.distinctLabels() != 1) {
    throw new AssertionError("duplicate edges " + Arrays.toString(duplicateEdges.labels()));
}
        Invariants.ensure(true, "unit ok");
    }
}
