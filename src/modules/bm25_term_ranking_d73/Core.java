package com.igorkan.modules.bm25_term_ranking_d73;

import java.util.*;

public final class Core implements Contract {
    @Override
public Types.Bm25Rank rank(Types.Document[] documents, int[] query) {
    if (documents == null || documents.length == 0) {
        return new Types.Bm25Rank(new int[0], new double[0]);
    }
    int documentCount = documents.length;
    int[] lengths = new int[documentCount];
    double totalLength = 0.0;
    for (int i = 0; i < documentCount; i++) {
        int[] terms = documents[i].terms();
        lengths[i] = terms == null ? 0 : terms.length;
        totalLength += lengths[i];
    }
    double averageLength = totalLength > 0.0 ? totalLength / documentCount : 1.0;
    int queryLength = query == null ? 0 : query.length;
    double[] scores = new double[documentCount];
    for (int i = 0; i < documentCount; i++) {
        if (queryLength == 0) {
            continue;
        }
        int[] terms = documents[i].terms();
        if (terms == null || terms.length == 0) {
            continue;
        }
        double documentScore = 0.0;
        for (int q = 0; q < queryLength; q++) {
            int term = query[q];
            int termFrequency = 0;
            for (int token : terms) {
                if (token == term) {
                    termFrequency++;
                }
            }
            if (termFrequency == 0) {
                continue;
            }
            int documentFrequency = 0;
            for (int j = 0; j < documentCount; j++) {
                int[] otherTerms = documents[j].terms();
                if (otherTerms == null) {
                    continue;
                }
                for (int token : otherTerms) {
                    if (token == term) {
                        documentFrequency++;
                        break;
                    }
                }
            }
            double idf = Math.log(1.0 + (documentCount - documentFrequency + 0.5)
                / (documentFrequency + 0.5));
            double numerator = termFrequency * 2.2;
            double denominator = termFrequency
                + 1.2 * (1.0 - 0.75 + 0.75 * lengths[i] / averageLength);
            documentScore += idf * numerator / denominator;
        }
        scores[i] = documentScore;
    }
    Integer[] order = new Integer[documentCount];
    for (int i = 0; i < documentCount; i++) {
        order[i] = i;
    }
    Arrays.sort(order, (left, right) -> {
        int comparison = Double.compare(scores[right], scores[left]);
        if (comparison != 0) {
            return comparison;
        }
        return Integer.compare(documents[left].id(), documents[right].id());
    });
    int[] docIds = new int[documentCount];
    double[] rankedScores = new double[documentCount];
    for (int i = 0; i < documentCount; i++) {
        docIds[i] = documents[order[i]].id();
        rankedScores[i] = scores[order[i]];
    }
    return new Types.Bm25Rank(docIds, rankedScores);
}
}
