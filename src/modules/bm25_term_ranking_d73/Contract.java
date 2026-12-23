package com.igorkan.modules.bm25_term_ranking_d73;

public interface Contract {
    Types.Bm25Rank rank(Types.Document[] documents, int[] query);
}
