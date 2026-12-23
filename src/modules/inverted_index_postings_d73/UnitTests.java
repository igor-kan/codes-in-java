package com.igorkan.modules.inverted_index_postings_d73;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
String[] documents = {
    "The quick brown fox",
    "Quick fox jumps",
    "brown dog"
};
Types.InvertedIndex index = core.build(documents);
if (index.documentCount() != 3 || index.postings().size() != 6) {
    throw new AssertionError("index shape count=" + index.documentCount()
        + " terms=" + index.postings().keySet());
}
List<Types.Posting> fox = index.postings().get("fox");
if (fox == null || fox.size() != 2) {
    throw new AssertionError("fox postings");
}
if (fox.get(0).docId() != 0 || !Arrays.equals(fox.get(0).positions(), new int[]{3})
    || fox.get(1).docId() != 1 || !Arrays.equals(fox.get(1).positions(), new int[]{1})) {
    throw new AssertionError("fox positions mismatch");
}
List<Types.Posting> brown = index.postings().get("brown");
if (brown == null || brown.size() != 2
    || brown.get(0).docId() != 0 || !Arrays.equals(brown.get(0).positions(), new int[]{2})
    || brown.get(1).docId() != 2 || !Arrays.equals(brown.get(1).positions(), new int[]{0})) {
    throw new AssertionError("brown postings mismatch");
}
Types.InvertedIndex punct = core.build(new String[]{"Hello, HELLO world!"});
List<Types.Posting> hello = punct.postings().get("hello");
if (hello == null || hello.size() != 1
    || !Arrays.equals(hello.get(0).positions(), new int[]{0, 1})) {
    throw new AssertionError("punctuation hello positions");
}
List<Types.Posting> world = punct.postings().get("world");
if (world == null || world.size() != 1
    || !Arrays.equals(world.get(0).positions(), new int[]{2})) {
    throw new AssertionError("punctuation world positions");
}
Types.InvertedIndex repeated = core.build(new String[]{"a b a"});
List<Types.Posting> aPosting = repeated.postings().get("a");
if (aPosting == null || aPosting.size() != 1
    || !Arrays.equals(aPosting.get(0).positions(), new int[]{0, 2})) {
    throw new AssertionError("repeated token positions");
}
if (!Arrays.equals(core.intersect(index, new String[]{"quick", "fox"}), new int[]{0, 1})) {
    throw new AssertionError("intersect quick fox");
}
if (!Arrays.equals(core.intersect(index, new String[]{"quick", "brown"}), new int[]{0})) {
    throw new AssertionError("intersect quick brown");
}
if (core.intersect(index, new String[]{"fox", "dog"}).length != 0) {
    throw new AssertionError("intersect disjoint");
}
if (!Arrays.equals(core.intersect(index, new String[]{"FOX"}), new int[]{0, 1})) {
    throw new AssertionError("intersect case fold");
}
if (!Arrays.equals(core.intersect(index, new String[]{"fox", "fox"}), new int[]{0, 1})) {
    throw new AssertionError("intersect duplicate terms");
}
if (core.intersect(index, new String[0]).length != 0) {
    throw new AssertionError("intersect empty terms");
}
if (core.intersect(index, new String[]{"missing"}).length != 0) {
    throw new AssertionError("intersect missing term");
}
if (!Arrays.equals(core.union(index, new String[]{"fox", "dog"}), new int[]{0, 1, 2})) {
    throw new AssertionError("union fox dog");
}
if (!Arrays.equals(core.union(index, new String[]{"quick", "dog"}), new int[]{0, 1, 2})) {
    throw new AssertionError("union quick dog");
}
if (!Arrays.equals(core.union(index, new String[]{"brown"}), new int[]{0, 2})) {
    throw new AssertionError("union brown");
}
if (core.union(index, new String[]{"missing"}).length != 0) {
    throw new AssertionError("union missing");
}
if (core.union(index, new String[0]).length != 0) {
    throw new AssertionError("union empty");
}
Types.InvertedIndex emptyIndex = core.build(new String[0]);
if (emptyIndex.documentCount() != 0 || !emptyIndex.postings().isEmpty()) {
    throw new AssertionError("empty index");
}
Types.InvertedIndex blank = core.build(new String[]{"", "   "});
if (blank.documentCount() != 2 || !blank.postings().isEmpty()) {
    throw new AssertionError("blank documents");
}
        Invariants.ensure(true, "unit ok");
    }
}
