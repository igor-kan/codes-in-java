package com.igorkan.modules.sorensen_dice_similarity_d73;

import java.util.*;

public final class Core implements Contract {
    private Set<String> bigrams(String text) {
    Set<String> result = new HashSet<>();
    if (text == null || text.length() < 2) {
        return result;
    }
    for (int i = 0; i + 1 < text.length(); i++) {
        result.add(text.substring(i, i + 2));
    }
    return result;
}

@Override
public Types.DiceResult compare(String first, String second) {
    String left = first == null ? "" : first;
    String right = second == null ? "" : second;
    Set<String> leftBigrams = bigrams(left);
    Set<String> rightBigrams = bigrams(right);
    int intersection = 0;
    for (String bigram : leftBigrams) {
        if (rightBigrams.contains(bigram)) {
            intersection++;
        }
    }
    int total = leftBigrams.size() + rightBigrams.size();
    double coefficient;
    if (total == 0) {
        coefficient = left.equals(right) ? 1.0 : 0.0;
    } else {
        coefficient = (2.0 * intersection) / total;
    }
    return new Types.DiceResult(coefficient, intersection, total);
}
}
