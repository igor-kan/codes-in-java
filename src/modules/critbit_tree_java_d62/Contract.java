package com.igorkan.modules.critbit_tree_java_d62;

public interface Contract {
    boolean put(String key, long value);
    java.util.OptionalLong get(String key);
    java.util.List<Types.PrefixMatch> withPrefix(String prefix);
    int size();
}
