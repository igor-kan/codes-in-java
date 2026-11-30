package com.igorkan.modules.leftist_heap_java_d63;

public interface Contract {
    void insert(long value);
    long peekMin();
    long popMin();
    int size();
}
