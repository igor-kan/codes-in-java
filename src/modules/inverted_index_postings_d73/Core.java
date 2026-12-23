package com.igorkan.modules.inverted_index_postings_d73;

import java.util.*;

public final class Core implements Contract {
    private List<String> tokenize(String text) {
    List<String> tokens = new ArrayList<>();
    if (text == null) {
        return tokens;
    }
    StringBuilder current = new StringBuilder();
    for (int i = 0; i < text.length(); i++) {
        char ch = text.charAt(i);
        if (Character.isLetterOrDigit(ch)) {
            current.append(Character.toLowerCase(ch));
        } else if (current.length() > 0) {
            tokens.add(current.toString());
            current.setLength(0);
        }
    }
    if (current.length() > 0) {
        tokens.add(current.toString());
    }
    return tokens;
}

private String normalizeTerm(String term) {
    if (term == null) {
        return "";
    }
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < term.length(); i++) {
        char ch = term.charAt(i);
        if (Character.isLetterOrDigit(ch)) {
            builder.append(Character.toLowerCase(ch));
        }
    }
    return builder.toString();
}

@Override
public Types.InvertedIndex build(String[] documents) {
    Map<String, List<Types.Posting>> postings = new TreeMap<>();
    if (documents == null) {
        return new Types.InvertedIndex(postings, 0);
    }
    for (int docId = 0; docId < documents.length; docId++) {
        List<String> tokens = tokenize(documents[docId]);
        Map<String, List<Integer>> local = new TreeMap<>();
        for (int position = 0; position < tokens.size(); position++) {
            local.computeIfAbsent(tokens.get(position), key -> new ArrayList<>())
                .add(position);
        }
        for (Map.Entry<String, List<Integer>> entry : local.entrySet()) {
            List<Integer> positionList = entry.getValue();
            int[] positions = new int[positionList.size()];
            for (int i = 0; i < positions.length; i++) {
                positions[i] = positionList.get(i);
            }
            postings.computeIfAbsent(entry.getKey(), key -> new ArrayList<>())
                .add(new Types.Posting(docId, positions));
        }
    }
    return new Types.InvertedIndex(postings, documents.length);
}

@Override
public int[] intersect(Types.InvertedIndex index, String[] terms) {
    if (index == null || terms == null || terms.length == 0) {
        return new int[0];
    }
    List<Integer> result = null;
    for (String term : terms) {
        String normalized = normalizeTerm(term);
        if (normalized.isEmpty()) {
            return new int[0];
        }
        List<Types.Posting> list = index.postings().get(normalized);
        if (list == null) {
            return new int[0];
        }
        List<Integer> ids = new ArrayList<>(list.size());
        for (Types.Posting posting : list) {
            ids.add(posting.docId());
        }
        if (result == null) {
            result = ids;
            continue;
        }
        Set<Integer> idSet = new HashSet<>(ids);
        List<Integer> filtered = new ArrayList<>();
        for (int id : result) {
            if (idSet.contains(id)) {
                filtered.add(id);
            }
        }
        result = filtered;
        if (result.isEmpty()) {
            return new int[0];
        }
    }
    int[] output = new int[result.size()];
    for (int i = 0; i < output.length; i++) {
        output[i] = result.get(i);
    }
    return output;
}

@Override
public int[] union(Types.InvertedIndex index, String[] terms) {
    if (index == null || terms == null || terms.length == 0) {
        return new int[0];
    }
    Set<Integer> merged = new TreeSet<>();
    for (String term : terms) {
        String normalized = normalizeTerm(term);
        if (normalized.isEmpty()) {
            continue;
        }
        List<Types.Posting> list = index.postings().get(normalized);
        if (list == null) {
            continue;
        }
        for (Types.Posting posting : list) {
            merged.add(posting.docId());
        }
    }
    int[] output = new int[merged.size()];
    int indexPosition = 0;
    for (int id : merged) {
        output[indexPosition] = id;
        indexPosition++;
    }
    return output;
}
}
