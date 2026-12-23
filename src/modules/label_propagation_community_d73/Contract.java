package com.igorkan.modules.label_propagation_community_d73;

public interface Contract {
    Types.CommunityResult detect(int nodeCount, int[][] edges, int maxIterations);
}
