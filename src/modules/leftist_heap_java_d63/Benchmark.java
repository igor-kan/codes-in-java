package com.igorkan.modules.leftist_heap_java_d63;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core heap = new Core();
        for (int i = 0; i < 512; i++) {
            heap.insert((i * 7919L) % 1009L);
        }
        while (heap.size() > 0) {
            sink += heap.popMin();
        }
        long ns = System.nanoTime() - t0;
        System.out.println("leftist_heap_java_d63 ns=" + ns + " sink=" + sink);
    }
}
