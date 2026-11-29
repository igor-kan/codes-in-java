package com.igorkan.modules.critbit_tree_java_d62;

import java.util.*;

public final class Core implements Contract {
    private static final int NONE = -1;

    private static final class Node {
        int crit;
        int left = NONE;
        int right = NONE;
        String key;
        long value;
        boolean leaf;
    }

    private final java.util.List<Node> nodes = new java.util.ArrayList<>();
    private int root = NONE;
    private int size;

    private static boolean bitAt(String key, int bitIndex) {
        int byteIndex = bitIndex >> 3;
        int value = byteIndex < key.length() ? key.charAt(byteIndex) & 0xFF : 0;
        return (value & (0x80 >>> (bitIndex & 7))) != 0;
    }

    private static boolean validKey(String key) {
        return key.indexOf(0) < 0;
    }

    private static int firstDiff(String a, String b) {
        int index = 0;
        while (bitAt(a, index) == bitAt(b, index)) {
            index++;
        }
        return index;
    }

    private int addNode(Node node) {
        nodes.add(node);
        return nodes.size() - 1;
    }

    private int join(int crit, int a, int b) {
        String newKey = nodes.get(b).key;
        int bit = 0x80 >>> (crit & 7);
        int byteIndex = crit >> 3;
        boolean goesRight = byteIndex < newKey.length()
            && (newKey.charAt(byteIndex) & 0xFF & bit) != 0;
        Node node = new Node();
        node.crit = crit;
        node.left = goesRight ? a : b;
        node.right = goesRight ? b : a;
        return addNode(node);
    }

    private int insertAt(int nodeIndex, int leaf, int crit) {
        if (nodeIndex == NONE) {
            return leaf;
        }
        Node node = nodes.get(nodeIndex);
        if (node.leaf || crit < node.crit) {
            return join(crit, nodeIndex, leaf);
        }
        int pos = node.crit;
        if (bitAt(nodes.get(leaf).key, pos)) {
            node.right = insertAt(node.right, leaf, crit);
        } else {
            node.left = insertAt(node.left, leaf, crit);
        }
        return nodeIndex;
    }

    @Override
    public boolean put(String key, long value) {
        if (key == null || !validKey(key)) {
            return false;
        }
        Node leaf = new Node();
        leaf.key = key;
        leaf.value = value;
        leaf.leaf = true;
        int leafIndex = addNode(leaf);
        if (root == NONE) {
            root = leafIndex;
            size++;
            return true;
        }
        int found = root;
        while (!nodes.get(found).leaf) {
            found = bitAt(key, nodes.get(found).crit) ? nodes.get(found).right : nodes.get(found).left;
        }
        if (nodes.get(found).key.equals(key)) {
            nodes.get(found).value = value;
            nodes.remove(nodes.size() - 1);
            return true;
        }
        int crit = firstDiff(key, nodes.get(found).key);
        root = insertAt(root, leafIndex, crit);
        size++;
        return true;
    }

    @Override
    public java.util.OptionalLong get(String key) {
        if (key == null || root == NONE) {
            return java.util.OptionalLong.empty();
        }
        int nodeIndex = root;
        while (!nodes.get(nodeIndex).leaf) {
            nodeIndex = bitAt(key, nodes.get(nodeIndex).crit)
                ? nodes.get(nodeIndex).right
                : nodes.get(nodeIndex).left;
        }
        Node node = nodes.get(nodeIndex);
        return node.key.equals(key) ? java.util.OptionalLong.of(node.value) : java.util.OptionalLong.empty();
    }

    private void collect(int nodeIndex, String prefix, java.util.List<Types.PrefixMatch> out) {
        Node node = nodes.get(nodeIndex);
        if (node.leaf) {
            if (node.key.startsWith(prefix)) {
                out.add(new Types.PrefixMatch(node.key, node.value));
            }
            return;
        }
        collect(node.left, prefix, out);
        collect(node.right, prefix, out);
    }

    private void walkPrefix(int nodeIndex, String prefix, int prefixBits, java.util.List<Types.PrefixMatch> out) {
        Node node = nodes.get(nodeIndex);
        if (node.leaf || node.crit >= prefixBits) {
            collect(nodeIndex, prefix, out);
            return;
        }
        if (bitAt(prefix, node.crit)) {
            walkPrefix(node.right, prefix, prefixBits, out);
        } else {
            walkPrefix(node.left, prefix, prefixBits, out);
        }
    }

    @Override
    public java.util.List<Types.PrefixMatch> withPrefix(String prefix) {
        java.util.List<Types.PrefixMatch> out = new java.util.ArrayList<>();
        if (prefix == null || root == NONE) {
            return out;
        }
        walkPrefix(root, prefix, prefix.length() * 8, out);
        out.sort((a, b) -> a.key().compareTo(b.key()));
        return out;
    }

    @Override
    public int size() {
        return size;
    }

    public Types.CritBitStats stats() {
        return new Types.CritBitStats(nodes.size(), size);
    }
}
