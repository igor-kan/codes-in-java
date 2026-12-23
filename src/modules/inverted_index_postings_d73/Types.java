package com.igorkan.modules.inverted_index_postings_d73;

public final class Types {
    private Types() {}
    public record Posting(int docId, int[] positions) {}

public record InvertedIndex(java.util.Map<String, java.util.List<Posting>> postings, int documentCount) {}
}
