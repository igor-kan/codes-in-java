package com.igorkan.modules.robdd_reduce_java_d62;

public interface Contract {
    int variable(int i);
    int and(int a, int b);
    int or(int a, int b);
    int xor(int a, int b);
    int not(int a);
    boolean evaluate(int root, boolean[] assignment);
    long satCount(int root);
    int nodeCount();
}
