package com.igorkan.modules.lru_java_d1224;

import java.util.*;

public final class Core implements Contract {
    private int cap = 1;
    private LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();
    @Override public void init(int capacity) {
        this.cap = Math.max(1, capacity);
        this.map = new LinkedHashMap<>(16, 0.75f, true) {
            private static final long serialVersionUID = 1L;
            @Override protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > cap;
            }
        };
    }
    @Override public void put(int key, int val) { map.put(key, val); }
    @Override public int get(int key) { return map.getOrDefault(key, -1); }
    @Override public int size() { return map.size(); }
}
