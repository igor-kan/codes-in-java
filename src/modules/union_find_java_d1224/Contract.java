package com.igorkan.modules.union_find_java_d1224;

public interface Contract {
    void init(int n); boolean union(int a, int b); boolean connected(int a, int b); int components();
}
