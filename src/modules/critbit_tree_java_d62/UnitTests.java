package com.igorkan.modules.critbit_tree_java_d62;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core tr = new Core();
        String[] keys = {"car", "cart", "cat", "dog", "do"};
        long[] values = {1L, 2L, 3L, 4L, 5L};
        for (int i = 0; i < keys.length; i++) {
            if (!tr.put(keys[i], values[i])) {
                throw new AssertionError("valid key rejected: " + keys[i]);
            }
        }
        if (tr.size() != 5) throw new AssertionError("size " + tr.size());
        if (tr.get("cart").orElse(-1L) != 2L) throw new AssertionError("lookup cart");
        if (tr.get("ca").isPresent()) throw new AssertionError("absent key reported present");
        List<Types.PrefixMatch> got = tr.withPrefix("car");
        if (got.size() != 2 || !got.get(0).key().equals("car") || !got.get(1).key().equals("cart")) {
            throw new AssertionError("prefix car: " + got);
        }
        if (!tr.put("car", 11L) || tr.size() != 5) throw new AssertionError("duplicate put");
        if (tr.get("car").orElse(-1L) != 11L) throw new AssertionError("duplicate value");
        if (tr.withPrefix("ca").size() != 3) throw new AssertionError("prefix ca count");
        if (tr.withPrefix("").size() != 5) throw new AssertionError("empty prefix count");
        if (!tr.withPrefix("zzz").isEmpty()) throw new AssertionError("absent prefix");
        if (tr.stats().entries != 5) throw new AssertionError("stats entries");
        Invariants.ensure(true, "unit ok");
    }
}
