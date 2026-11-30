package com.igorkan.modules.minhash_bottomk_java_d63;

public interface Contract {
    long[] signature(java.util.List<String> tokens, int k);
    double jaccard(long[] a, long[] b);
}
