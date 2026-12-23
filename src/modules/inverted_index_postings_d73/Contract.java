package com.igorkan.modules.inverted_index_postings_d73;

public interface Contract {
    Types.InvertedIndex build(String[] documents);
int[] intersect(Types.InvertedIndex index, String[] terms);
int[] union(Types.InvertedIndex index, String[] terms);
}
