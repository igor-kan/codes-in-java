package com.igorkan.modules.label_propagation_community_d73;

import java.util.*;

public final class Core implements Contract {
    @Override
public Types.CommunityResult detect(int nodeCount, int[][] edges, int maxIterations) {
    if (nodeCount <= 0) {
        return new Types.CommunityResult(new int[0], 0, 0);
    }
    List<List<Integer>> adjacency = new ArrayList<>();
    for (int i = 0; i < nodeCount; i++) {
        adjacency.add(new ArrayList<>());
    }
    if (edges != null) {
        for (int[] edge : edges) {
            if (edge == null || edge.length < 2) {
                continue;
            }
            int u = edge[0];
            int v = edge[1];
            if (u < 0 || u >= nodeCount || v < 0 || v >= nodeCount) {
                continue;
            }
            adjacency.get(u).add(v);
            adjacency.get(v).add(u);
        }
    }
    int[] labels = new int[nodeCount];
    for (int i = 0; i < nodeCount; i++) {
        labels[i] = i;
    }
    int iterations = 0;
    for (int step = 0; step < maxIterations; step++) {
        boolean changed = false;
        for (int node = 0; node < nodeCount; node++) {
            List<Integer> neighbors = adjacency.get(node);
            if (neighbors.isEmpty()) {
                continue;
            }
            int[] counts = new int[nodeCount];
            for (int neighbor : neighbors) {
                counts[labels[neighbor]]++;
            }
            int bestLabel = 0;
            int bestCount = -1;
            for (int label = 0; label < nodeCount; label++) {
                if (counts[label] > bestCount) {
                    bestCount = counts[label];
                    bestLabel = label;
                }
            }
            if (bestLabel != labels[node]) {
                labels[node] = bestLabel;
                changed = true;
            }
        }
        if (!changed) {
            break;
        }
        iterations++;
    }
    boolean[] seen = new boolean[nodeCount];
    int distinct = 0;
    for (int label : labels) {
        if (!seen[label]) {
            seen[label] = true;
            distinct++;
        }
    }
    return new Types.CommunityResult(labels, distinct, iterations);
}
}
