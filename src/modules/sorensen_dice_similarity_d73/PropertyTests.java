package com.igorkan.modules.sorensen_dice_similarity_d73;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
long seed = 730500L;
for (int trial = 0; trial < 180; trial++) {
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int leftLength = (int) ((seed >>> 1) % 9L);
    StringBuilder leftBuilder = new StringBuilder();
    for (int i = 0; i < leftLength; i++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        leftBuilder.append((char) ('a' + (int) ((seed >>> 1) % 3L)));
    }
    String left = leftBuilder.toString();
    seed = seed * 6364136223846793005L + 1442695040888963407L;
    int rightLength = (int) ((seed >>> 1) % 9L);
    StringBuilder rightBuilder = new StringBuilder();
    for (int i = 0; i < rightLength; i++) {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        rightBuilder.append((char) ('a' + (int) ((seed >>> 1) % 3L)));
    }
    String right = rightBuilder.toString();
    Types.DiceResult result = core.compare(left, right);
    Set<String> leftSet = new HashSet<>();
    for (int i = 0; i + 1 < left.length(); i++) {
        leftSet.add(left.substring(i, i + 2));
    }
    Set<String> rightSet = new HashSet<>();
    for (int i = 0; i + 1 < right.length(); i++) {
        rightSet.add(right.substring(i, i + 2));
    }
    int intersection = 0;
    for (String bigram : leftSet) {
        if (rightSet.contains(bigram)) {
            intersection++;
        }
    }
    int total = leftSet.size() + rightSet.size();
    double expected = total == 0
        ? (left.equals(right) ? 1.0 : 0.0)
        : (2.0 * intersection) / total;
    if (result.intersection() != intersection || result.totalBigrams() != total) {
        throw new AssertionError("trial " + trial + " counts mismatch " + result);
    }
    if (!Double.isFinite(result.coefficient())
        || result.coefficient() < 0.0 || result.coefficient() > 1.0) {
        throw new AssertionError("trial " + trial + " coefficient range " + result.coefficient());
    }
    if (Math.abs(result.coefficient() - expected) > 1e-12) {
        throw new AssertionError("trial " + trial + " coefficient mismatch got="
            + result.coefficient() + " want=" + expected);
    }
    if (intersection > Math.min(leftSet.size(), rightSet.size())) {
        throw new AssertionError("trial " + trial + " intersection bound");
    }
    Types.DiceResult self = core.compare(left, left);
    if (self.coefficient() != 1.0) {
        throw new AssertionError("trial " + trial + " self similarity " + self.coefficient());
    }
    Types.DiceResult swapped = core.compare(right, left);
    if (swapped.intersection() != result.intersection()
        || swapped.totalBigrams() != result.totalBigrams()
        || swapped.coefficient() != result.coefficient()) {
        throw new AssertionError("trial " + trial + " symmetry");
    }
    Types.DiceResult repeated = core.compare(left, right);
    if (repeated.coefficient() != result.coefficient()
        || repeated.intersection() != result.intersection()
        || repeated.totalBigrams() != result.totalBigrams()) {
        throw new AssertionError("trial " + trial + " nondeterministic");
    }
}
    }
}
