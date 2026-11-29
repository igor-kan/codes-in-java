package com.igorkan.modules.critbit_tree_java_d62;

public final class Types {
    private Types() {}
    public record PrefixMatch(String key, long value) {}

    public static final class CritBitStats {
        public final int nodes;
        public final int entries;

        public CritBitStats(int nodes, int entries) {
            this.nodes = nodes;
            this.entries = entries;
        }
    }
}
