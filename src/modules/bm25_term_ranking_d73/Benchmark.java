package com.igorkan.modules.bm25_term_ranking_d73;

import java.util.*;

public final class Benchmark {
    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long sink = 0;
        Core core = new Core();
Types.Document[] docs = new Types.Document[32];
for (int i = 0; i < docs.length; i++) {
    int[] terms = new int[6];
    for (int j = 0; j < terms.length; j++) {
        terms[j] = 1 + ((i * 3 + j * 5) % 12);
    }
    docs[i] = new Types.Document(i + 1, terms);
}
int[] query = new int[]{1, 2, 3};
for (int rep = 0; rep < 600; rep++) {
    sink += core.rank(docs, query).docIds().length;
}
        long ns = System.nanoTime() - t0;
        System.out.println("bm25_term_ranking_d73 ns=" + ns + " sink=" + sink);
    }
}
