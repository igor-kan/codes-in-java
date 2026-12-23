package com.igorkan.modules.bm25_term_ranking_d73;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
Types.Document[] docs = {
    new Types.Document(10, new int[]{1, 2, 3}),
    new Types.Document(20, new int[]{1, 1, 2}),
    new Types.Document(30, new int[]{4, 5})
};
Types.Bm25Rank ranked = core.rank(docs, new int[]{1});
if (ranked.docIds().length != 3 || ranked.scores().length != 3) {
    throw new AssertionError("rank lengths " + Arrays.toString(ranked.docIds()));
}
if (!Arrays.equals(ranked.docIds(), new int[]{20, 10, 30})) {
    throw new AssertionError("rank order " + Arrays.toString(ranked.docIds()));
}
if (!(ranked.scores()[0] > ranked.scores()[1] && ranked.scores()[1] > ranked.scores()[2])) {
    throw new AssertionError("rank scores " + Arrays.toString(ranked.scores()));
}
if (ranked.scores()[2] != 0.0) {
    throw new AssertionError("absent term must score zero, got " + ranked.scores()[2]);
}
Types.Document[] lengthDocs = {
    new Types.Document(1, new int[]{7}),
    new Types.Document(2, new int[]{7, 8, 9, 10, 11})
};
Types.Bm25Rank lengthRank = core.rank(lengthDocs, new int[]{7});
if (lengthRank.docIds()[0] != 1 || !(lengthRank.scores()[0] > lengthRank.scores()[1])) {
    throw new AssertionError("length normalization " + Arrays.toString(lengthRank.scores()));
}
Types.Document[] tieDocs = {
    new Types.Document(30, new int[]{1}),
    new Types.Document(10, new int[]{2}),
    new Types.Document(20, new int[]{3})
};
Types.Bm25Rank ties = core.rank(tieDocs, new int[]{99});
if (!Arrays.equals(ties.docIds(), new int[]{10, 20, 30})) {
    throw new AssertionError("tie doc ids " + Arrays.toString(ties.docIds()));
}
for (double score : ties.scores()) {
    if (score != 0.0) {
        throw new AssertionError("tie score must be zero");
    }
}
Types.Bm25Rank emptyQuery = core.rank(tieDocs, new int[0]);
if (!Arrays.equals(emptyQuery.docIds(), new int[]{10, 20, 30})) {
    throw new AssertionError("empty query order " + Arrays.toString(emptyQuery.docIds()));
}
Types.Bm25Rank emptyCorpus = core.rank(new Types.Document[0], new int[]{1});
if (emptyCorpus.docIds().length != 0 || emptyCorpus.scores().length != 0) {
    throw new AssertionError("empty corpus " + Arrays.toString(emptyCorpus.docIds()));
}
Types.Bm25Rank single = core.rank(new Types.Document[]{new Types.Document(5, new int[]{1, 1})}, new int[]{1});
if (single.docIds().length != 1 || single.docIds()[0] != 5 || !Double.isFinite(single.scores()[0])
    || single.scores()[0] <= 0.0) {
    throw new AssertionError("single document rank " + Arrays.toString(single.scores()));
}
Types.Document[] multiDocs = {
    new Types.Document(1, new int[]{1, 2}),
    new Types.Document(2, new int[]{1, 3}),
    new Types.Document(3, new int[]{3, 4, 5})
};
Types.Bm25Rank multi = core.rank(multiDocs, new int[]{1, 2});
if (!Arrays.equals(multi.docIds(), new int[]{1, 2, 3})) {
    throw new AssertionError("multi query order " + Arrays.toString(multi.docIds()));
}
Types.Bm25Rank once = core.rank(multiDocs, new int[]{1});
Types.Bm25Rank twice = core.rank(multiDocs, new int[]{1, 1});
if (Math.abs(twice.scores()[0] - 2.0 * once.scores()[0]) > 1e-12) {
    throw new AssertionError("duplicate query term scaling");
}
Types.Document[] emptyTerms = new Types.Document[]{
    new Types.Document(2, new int[0]),
    new Types.Document(1, new int[]{3})
};
Types.Bm25Rank emptyTermsRank = core.rank(emptyTerms, new int[]{3});
if (emptyTermsRank.docIds()[0] != 1 || emptyTermsRank.scores()[1] != 0.0) {
    throw new AssertionError("empty doc terms rank " + Arrays.toString(emptyTermsRank.scores()));
}
        Invariants.ensure(true, "unit ok");
    }
}
