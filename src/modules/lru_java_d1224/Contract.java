package com.igorkan.modules.lru_java_d1224;

public interface Contract {
    void init(int capacity); void put(int key, int val); int get(int key); int size();
}
