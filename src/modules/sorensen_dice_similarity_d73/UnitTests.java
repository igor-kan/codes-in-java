package com.igorkan.modules.sorensen_dice_similarity_d73;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
Types.DiceResult night = core.compare("night", "nacht");
if (night.intersection() != 1 || night.totalBigrams() != 8
    || Math.abs(night.coefficient() - 0.25) > 1e-12) {
    throw new AssertionError("night/nacht " + night);
}
Types.DiceResult identical = core.compare("abcd", "abcd");
if (identical.intersection() != 3 || identical.totalBigrams() != 6
    || identical.coefficient() != 1.0) {
    throw new AssertionError("identical " + identical);
}
Types.DiceResult disjoint = core.compare("abc", "xyz");
if (disjoint.intersection() != 0 || disjoint.totalBigrams() != 4
    || disjoint.coefficient() != 0.0) {
    throw new AssertionError("disjoint " + disjoint);
}
Types.DiceResult bothEmpty = core.compare("", "");
if (bothEmpty.intersection() != 0 || bothEmpty.totalBigrams() != 0
    || bothEmpty.coefficient() != 1.0) {
    throw new AssertionError("both empty " + bothEmpty);
}
Types.DiceResult emptyVsWord = core.compare("", "ab");
if (emptyVsWord.intersection() != 0 || emptyVsWord.totalBigrams() != 1
    || emptyVsWord.coefficient() != 0.0) {
    throw new AssertionError("empty vs word " + emptyVsWord);
}
Types.DiceResult sameSingle = core.compare("a", "a");
if (sameSingle.totalBigrams() != 0 || sameSingle.coefficient() != 1.0) {
    throw new AssertionError("same single " + sameSingle);
}
Types.DiceResult diffSingle = core.compare("a", "b");
if (diffSingle.totalBigrams() != 0 || diffSingle.coefficient() != 0.0) {
    throw new AssertionError("different single " + diffSingle);
}
Types.DiceResult repeats = core.compare("aaa", "aa");
if (repeats.intersection() != 1 || repeats.totalBigrams() != 2
    || repeats.coefficient() != 1.0) {
    throw new AssertionError("repeats " + repeats);
}
Types.DiceResult caseSensitive = core.compare("AB", "ab");
if (caseSensitive.intersection() != 0 || caseSensitive.totalBigrams() != 2
    || caseSensitive.coefficient() != 0.0) {
    throw new AssertionError("case sensitivity " + caseSensitive);
}
Types.DiceResult partial = core.compare("abcy", "abcd");
if (partial.intersection() != 2 || partial.totalBigrams() != 6
    || Math.abs(partial.coefficient() - 2.0 / 3.0) > 1e-12) {
    throw new AssertionError("partial " + partial);
}
Types.DiceResult reversed = core.compare("nacht", "night");
if (reversed.intersection() != night.intersection()
    || reversed.totalBigrams() != night.totalBigrams()
    || reversed.coefficient() != night.coefficient()) {
    throw new AssertionError("symmetry " + reversed);
}
Types.DiceResult nullPair = core.compare(null, null);
if (nullPair.coefficient() != 1.0 || nullPair.totalBigrams() != 0) {
    throw new AssertionError("null pair " + nullPair);
}
Types.DiceResult nullLeft = core.compare(null, "ab");
if (nullLeft.coefficient() != 0.0 || nullLeft.totalBigrams() != 1) {
    throw new AssertionError("null left " + nullLeft);
}
        Invariants.ensure(true, "unit ok");
    }
}
