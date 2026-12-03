package com.igorkan.modules.splay_tree_java_d65;

public final class Types {
    private Types() {}
    public static final class SplayNode {
        long key;
        int size;
        SplayNode left;
        SplayNode right;

        SplayNode(long key) {
            this.key = key;
            this.size = 1;
        }
    }

    public static final class SplaySet {
        SplayNode root;
        int count;
    }
}
