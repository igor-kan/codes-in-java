package com.igorkan.modules.critbit_tree_java_d62;

import java.util.*;

public final class PropertyTests {
    public static void main(String[] args) throws Exception {
        long f = Concurrent.parallelFoldPair(new long[]{1, 2}, new long[]{3, 4});
        if (f == 0L) throw new AssertionError("zero fold");
        Core tr = new Core();
        long seed = 0xabcdef1234567890L;
        String letters = "abcdef";
        Map<String, Long> reference = new HashMap<>();
        for (int round = 0; round < 60; round++) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int length = (int) ((seed >>> 1) % 6) + 1;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < length; i++) {
                seed = seed * 6364136223846793005L + 1442695040888963407L;
                sb.append(letters.charAt((int) ((seed >>> 1) % 6)));
            }
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            long value = (seed >>> 1) % 1000L;
            if (!tr.put(sb.toString(), value)) throw new AssertionError("valid key rejected");
            reference.put(sb.toString(), value);
        }
        if (tr.size() != reference.size()) throw new AssertionError("size mismatch");
        for (Map.Entry<String, Long> entry : reference.entrySet()) {
            if (tr.get(entry.getKey()).orElse(-1L) != entry.getValue()) {
                throw new AssertionError("lookup " + entry.getKey());
            }
        }
        String[] prefixes = {"", "a", "ab", "abc", "f"};
        for (String prefix : prefixes) {
            List<Types.PrefixMatch> got = tr.withPrefix(prefix);
            int want = 0;
            for (String key : reference.keySet()) {
                if (key.startsWith(prefix)) want++;
            }
            if (got.size() != want) throw new AssertionError("prefix " + prefix);
            for (int i = 1; i < got.size(); i++) {
                if (got.get(i - 1).key().compareTo(got.get(i).key()) >= 0) {
                    throw new AssertionError("prefix output not sorted");
                }
            }
        }
    }
}
