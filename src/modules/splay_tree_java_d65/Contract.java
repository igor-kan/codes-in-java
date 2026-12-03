package com.igorkan.modules.splay_tree_java_d65;

public interface Contract {
    Types.SplaySet create();
    void insert(Types.SplaySet set, long key);
    boolean contains(Types.SplaySet set, long key);
    boolean remove(Types.SplaySet set, long key);
    long kthSmallest(Types.SplaySet set, int k);
    int size(Types.SplaySet set);
}
