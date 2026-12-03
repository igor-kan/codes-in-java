package com.igorkan.modules.splay_tree_java_d65;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core core = new Core();
        Types.SplaySet set = core.create();
        java.util.TreeSet<Long> reference = new java.util.TreeSet<>();
        long seed = 246813579L;
        for (int op = 0; op < 220; op++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            long key = ((seed >>> 5) % 40L) - 20L;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int kind = (int) ((seed >>> 7) % 4L);
            if (kind == 0) {
                core.insert(set, key);
                reference.add(key);
                if (core.size(set) != reference.size()) {
                    throw new AssertionError("insert size mismatch at op " + op);
                }
            } else if (kind == 1) {
                boolean got = core.remove(set, key);
                boolean want = reference.remove(key);
                if (got != want || core.size(set) != reference.size()) {
                    throw new AssertionError("remove mismatch at op " + op);
                }
            } else if (kind == 2) {
                if (core.contains(set, key) != reference.contains(key)) {
                    throw new AssertionError("contains mismatch at op " + op);
                }
            } else if (!reference.isEmpty()) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                int rank = 1 + (int) ((seed >>> 9) % (long) reference.size());
                long want = 0L;
                int position = 1;
                for (long value : reference) {
                    if (position == rank) {
                        want = value;
                        break;
                    }
                    position++;
                }
                if (core.kthSmallest(set, rank) != want) {
                    throw new AssertionError("rank mismatch at op " + op);
                }
            }
        }
    }
}
