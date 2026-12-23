package com.igorkan.modules.inverted_index_postings_d73;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
String[] docs = new String[24];
for (int i = 0; i < docs.length; i++) {
    StringBuilder builder = new StringBuilder();
    for (int j = 0; j < 8; j++) {
        if (j > 0) {
            builder.append(' ');
        }
        builder.append("term").append((i * 5 + j * 3) % 10);
    }
    docs[i] = builder.toString();
}
Types.InvertedIndex index = core.build(docs);
String[] query = new String[]{"term1", "term2", "term3"};
for (int rep = 0; rep < 800; rep++) {
    sink += core.intersect(index, query).length;
    sink += core.union(index, query).length;
}
        long ns = System.nanoTime() - t0;
        System.out.println("inverted_index_postings_d73 ns=" + ns + " sink=" + sink);
    }
}
