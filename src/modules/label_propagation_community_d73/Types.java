package com.igorkan.modules.label_propagation_community_d73;

public final class Types {
    private Types() {}
    public record CommunityResult(int[] labels, int distinctLabels, int iterations) {}
}
