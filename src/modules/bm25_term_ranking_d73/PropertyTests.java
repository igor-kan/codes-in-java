package com.igorkan.modules.bm25_term_ranking_d73;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
long seed = 730200L;
for (int trial = 0; trial < 130; trial++) {
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int documentCount = 1 + (int) ((seed >>> 1) % 8L);
    Types.Document[] documents = new Types.Document[documentCount];
    int[][] termArrays = new int[documentCount][];
    for (int i = 0; i < documentCount; i++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int length = (int) ((seed >>> 1) % 9L);
        int[] terms = new int[length];
        for (int k = 0; k < length; k++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            terms[k] = 1 + (int) ((seed >>> 1) % 5L);
        }
        termArrays[i] = terms;
        documents[i] = new Types.Document(i * 7 + 3, terms);
    }
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int queryLength = (int) ((seed >>> 1) % 4L);
    int[] query = new int[queryLength];
    for (int q = 0; q < queryLength; q++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        query[q] = 1 + (int) ((seed >>> 1) % 5L);
    }
    Types.Bm25Rank rank = core.rank(documents, query);
    if (rank.docIds().length != documentCount || rank.scores().length != documentCount) {
        throw new AssertionError("trial " + trial + " rank length");
    }
    double totalLength = 0.0;
    for (int[] terms : termArrays) {
        totalLength += terms.length;
    }
    double averageLength = totalLength > 0.0 ? totalLength / documentCount : 1.0;
    double[] reference = new double[documentCount];
    for (int i = 0; i < documentCount; i++) {
        double score = 0.0;
        for (int q = 0; q < query.length; q++) {
            int term = query[q];
            int termFrequency = 0;
            for (int token : termArrays[i]) {
                if (token == term) {
                    termFrequency++;
                }
            }
            if (termFrequency == 0) {
                continue;
            }
            int documentFrequency = 0;
            for (int j = 0; j < documentCount; j++) {
                for (int token : termArrays[j]) {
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
                + 1.2 * (1.0 - 0.75 + 0.75 * termArrays[i].length / averageLength);
            score += idf * numerator / denominator;
        }
        reference[i] = score;
    }
    boolean[] seenIds = new boolean[documentCount];
    for (int rankIndex = 0; rankIndex < documentCount; rankIndex++) {
        int docId = rank.docIds()[rankIndex];
        int docIndex = -1;
        for (int i = 0; i < documentCount; i++) {
            if (documents[i].id() == docId) {
                docIndex = i;
                break;
            }
        }
        if (docIndex < 0 || seenIds[docIndex]) {
            throw new AssertionError("trial " + trial + " duplicate or unknown doc id " + docId);
        }
        seenIds[docIndex] = true;
        double got = rank.scores()[rankIndex];
        if (!Double.isFinite(got) || got < 0.0) {
            throw new AssertionError("trial " + trial + " invalid score " + got);
        }
        double expected = reference[docIndex];
        if (Math.abs(got - expected) > 1e-9 * Math.max(1.0, Math.abs(expected))) {
            throw new AssertionError("trial " + trial + " score mismatch got=" + got + " want=" + expected);
        }
        if (rankIndex > 0) {
            int previousId = rank.docIds()[rankIndex - 1];
            double previousScore = rank.scores()[rankIndex - 1];
            if (previousScore < got || (previousScore == got && previousId > docId)) {
                throw new AssertionError("trial " + trial + " ordering violation");
            }
        }
    }
    Types.Bm25Rank repeated = core.rank(documents, query);
    if (!Arrays.equals(repeated.docIds(), rank.docIds())
        || !Arrays.equals(repeated.scores(), rank.scores())) {
        throw new AssertionError("trial " + trial + " nondeterministic");
    }
}
    }
}
