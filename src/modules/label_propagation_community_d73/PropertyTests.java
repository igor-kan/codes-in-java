package com.igorkan.modules.label_propagation_community_d73;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
long seed = 730100L;
for (int trial = 0; trial < 140; trial++) {
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int nodeCount = 1 + (int) ((seed >>> 1) % 9L);
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int edgeCount = (int) ((seed >>> 1) % 16L);
    int[][] edges = new int[edgeCount][2];
    List<List<Integer>> adjacency = new ArrayList<>();
    for (int i = 0; i < nodeCount; i++) {
        adjacency.add(new ArrayList<>());
    }
    for (int i = 0; i < edgeCount; i++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int u = (int) ((seed >>> 1) % (nodeCount + 2L)) - 1;
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int v = (int) ((seed >>> 1) % (nodeCount + 2L)) - 1;
        edges[i][0] = u;
        edges[i][1] = v;
        if (u >= 0 && u < nodeCount && v >= 0 && v < nodeCount) {
            adjacency.get(u).add(v);
            adjacency.get(v).add(u);
        }
    }
    Types.CommunityResult result = core.detect(nodeCount, edges, 200);
    if (result.labels().length != nodeCount) {
        throw new AssertionError("trial " + trial + " labels length");
    }
    boolean[] seen = new boolean[nodeCount];
    int distinct = 0;
    for (int label : result.labels()) {
        if (label < 0 || label >= nodeCount) {
            throw new AssertionError("trial " + trial + " label out of range " + label);
        }
        if (!seen[label]) {
            seen[label] = true;
            distinct++;
        }
    }
    if (distinct != result.distinctLabels()) {
        throw new AssertionError("trial " + trial + " distinct mismatch");
    }
    if (result.iterations() < 0 || result.iterations() > 200) {
        throw new AssertionError("trial " + trial + " iterations " + result.iterations());
    }
    if (result.iterations() < 200) {
        for (int node = 0; node < nodeCount; node++) {
            List<Integer> neighbors = adjacency.get(node);
            if (neighbors.isEmpty()) {
                continue;
            }
            boolean appears = false;
            for (int neighbor : neighbors) {
                if (result.labels()[neighbor] == result.labels()[node]) {
                    appears = true;
                    break;
                }
            }
            if (!appears) {
                throw new AssertionError("trial " + trial + " unstable label at " + node);
            }
        }
    }
    Types.CommunityResult repeated = core.detect(nodeCount, edges, 200);
    if (!Arrays.equals(repeated.labels(), result.labels())
        || repeated.distinctLabels() != result.distinctLabels()
        || repeated.iterations() != result.iterations()) {
        throw new AssertionError("trial " + trial + " nondeterministic");
    }
    if (nodeCount >= 2) {
        int completeCount = nodeCount * (nodeCount - 1) / 2;
        int[][] complete = new int[completeCount][2];
        int index = 0;
        for (int left = 0; left < nodeCount; left++) {
            for (int right = left + 1; right < nodeCount; right++) {
                complete[index][0] = left;
                complete[index][1] = right;
                index++;
            }
        }
        Types.CommunityResult clique = core.detect(nodeCount, complete, 200);
        if (clique.distinctLabels() != 1) {
            throw new AssertionError("trial " + trial + " clique distinct " + clique.distinctLabels());
        }
        for (int label : clique.labels()) {
            if (label != clique.labels()[0]) {
                throw new AssertionError("trial " + trial + " clique split");
            }
        }
    }
}
    }
}
