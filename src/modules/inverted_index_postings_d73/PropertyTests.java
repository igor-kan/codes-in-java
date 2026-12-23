package com.igorkan.modules.inverted_index_postings_d73;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
String[] vocabulary = {"alpha", "beta", "gamma", "delta", "epsilon"};
long seed = 730300L;
for (int trial = 0; trial < 140; trial++) {
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int documentCount = 1 + (int) ((seed >>> 1) % 6L);
    String[] documents = new String[documentCount];
    List<List<String>> tokenLists = new ArrayList<>();
    for (int i = 0; i < documentCount; i++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        int length = (int) ((seed >>> 1) % 7L);
        List<String> tokens = new ArrayList<>();
        StringBuilder builder = new StringBuilder();
        for (int k = 0; k < length; k++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            String word = vocabulary[(int) ((seed >>> 1) % 4L)];
            tokens.add(word);
            if (builder.length() > 0) {
                builder.append(' ');
            }
            builder.append(word);
        }
        tokenLists.add(tokens);
        documents[i] = builder.toString();
    }
    Types.InvertedIndex index = core.build(documents);
    if (index.documentCount() != documentCount) {
        throw new AssertionError("trial " + trial + " document count");
    }
    Map<String, Set<Integer>> expected = new TreeMap<>();
    for (int i = 0; i < documentCount; i++) {
        for (String token : tokenLists.get(i)) {
            expected.computeIfAbsent(token, key -> new TreeSet<>()).add(i);
        }
    }
    if (!index.postings().keySet().equals(expected.keySet())) {
        throw new AssertionError("trial " + trial + " term dictionary mismatch");
    }
    for (Map.Entry<String, List<Types.Posting>> entry : index.postings().entrySet()) {
        Set<Integer> expectedDocs = expected.get(entry.getKey());
        List<Integer> actualDocs = new ArrayList<>();
        int previousDoc = -1;
        for (Types.Posting posting : entry.getValue()) {
            if (posting.docId() <= previousDoc || posting.docId() >= documentCount) {
                throw new AssertionError("trial " + trial + " doc order");
            }
            previousDoc = posting.docId();
            actualDocs.add(posting.docId());
            int[] positions = posting.positions();
            List<String> tokens = tokenLists.get(posting.docId());
            int previousPosition = -1;
            for (int position : positions) {
                if (position <= previousPosition || position >= tokens.size()) {
                    throw new AssertionError("trial " + trial + " position order");
                }
                previousPosition = position;
                if (!tokens.get(position).equals(entry.getKey())) {
                    throw new AssertionError("trial " + trial + " position token mismatch");
                }
            }
            int totalMatches = 0;
            for (String token : tokens) {
                if (token.equals(entry.getKey())) {
                    totalMatches++;
                }
            }
            if (totalMatches != positions.length) {
                throw new AssertionError("trial " + trial + " position count mismatch");
            }
        }
        if (!actualDocs.equals(new ArrayList<>(expectedDocs))) {
            throw new AssertionError("trial " + trial + " posting doc mismatch");
        }
    }
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int queryLength = 1 + (int) ((seed >>> 1) % 3L);
    String[] query = new String[queryLength];
    for (int q = 0; q < queryLength; q++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        query[q] = vocabulary[(int) ((seed >>> 1) % 5L)];
    }
    Set<Integer> bruteIntersection = null;
    Set<Integer> bruteUnion = new TreeSet<>();
    for (String term : query) {
        Set<Integer> docsForTerm = expected.get(term);
        if (docsForTerm == null) {
            docsForTerm = new TreeSet<>();
        }
        bruteUnion.addAll(docsForTerm);
        if (bruteIntersection == null) {
            bruteIntersection = new TreeSet<>(docsForTerm);
        } else {
            bruteIntersection.retainAll(docsForTerm);
        }
    }
    int[] expectedIntersection = new int[bruteIntersection.size()];
    int interIndex = 0;
    for (int id : bruteIntersection) {
        expectedIntersection[interIndex] = id;
        interIndex++;
    }
    int[] expectedUnion = new int[bruteUnion.size()];
    int unionIndex = 0;
    for (int id : bruteUnion) {
        expectedUnion[unionIndex] = id;
        unionIndex++;
    }
    int[] gotIntersection = core.intersect(index, query);
    int[] gotUnion = core.union(index, query);
    if (!Arrays.equals(gotIntersection, expectedIntersection)) {
        throw new AssertionError("trial " + trial + " intersection mismatch got="
            + Arrays.toString(gotIntersection) + " want=" + Arrays.toString(expectedIntersection));
    }
    if (!Arrays.equals(gotUnion, expectedUnion)) {
        throw new AssertionError("trial " + trial + " union mismatch got="
            + Arrays.toString(gotUnion) + " want=" + Arrays.toString(expectedUnion));
    }
    Types.InvertedIndex again = core.build(documents);
    if (again.postings().size() != index.postings().size()) {
        throw new AssertionError("trial " + trial + " nondeterministic term count");
    }
    for (String term : index.postings().keySet()) {
        List<Types.Posting> first = index.postings().get(term);
        List<Types.Posting> second = again.postings().get(term);
        if (first.size() != second.size()) {
            throw new AssertionError("trial " + trial + " nondeterministic posting size");
        }
        for (int i = 0; i < first.size(); i++) {
            if (first.get(i).docId() != second.get(i).docId()
                || !Arrays.equals(first.get(i).positions(), second.get(i).positions())) {
                throw new AssertionError("trial " + trial + " nondeterministic posting");
            }
        }
    }
}
    }
}
