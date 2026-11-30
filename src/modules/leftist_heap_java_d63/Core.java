package com.igorkan.modules.leftist_heap_java_d63;

import java.util.*;

public final class Core implements Contract {
    private Types.LeftistNode root;
    private int count;

    private static int rankOf(Types.LeftistNode node) {
        return node == null ? 0 : node.rank;
    }

    private static Types.LeftistNode merge(Types.LeftistNode firstArg, Types.LeftistNode secondArg) {
        if (firstArg == null) {
            return secondArg;
        }
        if (secondArg == null) {
            return firstArg;
        }
        Types.LeftistNode first = firstArg;
        Types.LeftistNode second = secondArg;
        if (first.value > second.value) {
            first = secondArg;
            second = firstArg;
        }
        first.right = merge(first.right, second);
        if (rankOf(first.left) < rankOf(first.right)) {
            Types.LeftistNode swap = first.left;
            first.left = first.right;
            first.right = swap;
        }
        first.rank = rankOf(first.right) + 1;
        return first;
    }

    @Override
    public void insert(long value) {
        root = merge(root, new Types.LeftistNode(value));
        count++;
    }

    @Override
    public long peekMin() {
        if (root == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.EMPTY_INPUT, "empty heap");
        }
        return root.value;
    }

    @Override
    public long popMin() {
        if (root == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.EMPTY_INPUT, "empty heap");
        }
        long value = root.value;
        root = merge(root.left, root.right);
        count--;
        return value;
    }

    @Override
    public int size() {
        return count;
    }
}
