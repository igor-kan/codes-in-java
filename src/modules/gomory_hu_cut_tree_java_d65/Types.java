package com.igorkan.modules.gomory_hu_cut_tree_java_d65;

public final class Types {
    private Types() {}
    public record CutTree(int[] parent, long[] flow) {
        public CutTree {
            parent = parent.clone();
            flow = flow.clone();
        }
    }
}
