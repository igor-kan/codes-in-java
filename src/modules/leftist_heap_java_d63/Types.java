package com.igorkan.modules.leftist_heap_java_d63;

public final class Types {
    private Types() {}
    public static final class LeftistNode {
        public final long value;
        public int rank;
        public LeftistNode left;
        public LeftistNode right;

        public LeftistNode(long value) {
            this.value = value;
            this.rank = 1;
        }
    }
}
