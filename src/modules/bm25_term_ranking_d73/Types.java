package com.igorkan.modules.bm25_term_ranking_d73;

public final class Types {
    private Types() {}
    public record Document(int id, int[] terms) {}

public record Bm25Rank(int[] docIds, double[] scores) {}
}
