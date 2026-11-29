package com.igorkan.modules.robdd_reduce_java_d62;

import java.util.*;

public final class Core implements Contract {
    private static final int OP_AND = 0;
    private static final int OP_OR = 1;
    private static final int OP_XOR = 2;

    private record NodeKey(int variable, int low, int high) {}

    private record ApplyKey(int op, int a, int b) {}

    private record SatKey(int node, int level) {}

    private static final class Node {
        final int variable;
        final int low;
        final int high;

        Node(int variable, int low, int high) {
            this.variable = variable;
            this.low = low;
            this.high = high;
        }
    }

    private final int n;
    private final java.util.List<Node> nodes = new java.util.ArrayList<>();
    private final java.util.Map<NodeKey, Integer> unique = new java.util.HashMap<>();
    private final java.util.Map<ApplyKey, Integer> applyMemo = new java.util.HashMap<>();
    private final java.util.Map<Integer, Integer> notMemo = new java.util.HashMap<>();
    private final java.util.Map<SatKey, Long> satMemo = new java.util.HashMap<>();

    public Core(int n) {
        this.n = Math.max(n, 0);
        nodes.add(new Node(this.n, 0, 0));
        nodes.add(new Node(this.n, 0, 0));
    }

    private int varOf(int id) {
        if (id == Types.BDD_FALSE || id == Types.BDD_TRUE) {
            return n;
        }
        return nodes.get(id).variable;
    }

    private int mk(int variable, int low, int high) {
        if (low == high) {
            return low;
        }
        NodeKey key = new NodeKey(variable, low, high);
        Integer existing = unique.get(key);
        if (existing != null) {
            return existing;
        }
        int id = nodes.size();
        nodes.add(new Node(variable, low, high));
        unique.put(key, id);
        return id;
    }

    @Override
    public int variable(int i) {
        if (i < 0 || i >= n) {
            return Types.BDD_FALSE;
        }
        return mk(i, Types.BDD_FALSE, Types.BDD_TRUE);
    }

    @Override
    public int not(int a) {
        if (a == Types.BDD_FALSE) {
            return Types.BDD_TRUE;
        }
        if (a == Types.BDD_TRUE) {
            return Types.BDD_FALSE;
        }
        Integer cached = notMemo.get(a);
        if (cached != null) {
            return cached;
        }
        Node node = nodes.get(a);
        int low = not(node.low);
        int high = not(node.high);
        int result = mk(node.variable, low, high);
        notMemo.put(a, result);
        return result;
    }

    private int apply(int op, int a, int b) {
        if (op == OP_AND) {
            if (a == Types.BDD_FALSE || b == Types.BDD_FALSE) return Types.BDD_FALSE;
            if (a == Types.BDD_TRUE) return b;
            if (b == Types.BDD_TRUE) return a;
        } else if (op == OP_OR) {
            if (a == Types.BDD_TRUE || b == Types.BDD_TRUE) return Types.BDD_TRUE;
            if (a == Types.BDD_FALSE) return b;
            if (b == Types.BDD_FALSE) return a;
        } else {
            if (a == Types.BDD_FALSE) return b;
            if (b == Types.BDD_FALSE) return a;
            if (a == Types.BDD_TRUE) return not(b);
            if (b == Types.BDD_TRUE) return not(a);
        }
        ApplyKey key = new ApplyKey(op, a, b);
        Integer cached = applyMemo.get(key);
        if (cached != null) {
            return cached;
        }
        int va = varOf(a);
        int vb = varOf(b);
        int v = Math.min(va, vb);
        int aLow = va == v ? nodes.get(a).low : a;
        int aHigh = va == v ? nodes.get(a).high : a;
        int bLow = vb == v ? nodes.get(b).low : b;
        int bHigh = vb == v ? nodes.get(b).high : b;
        int low = apply(op, aLow, bLow);
        int high = apply(op, aHigh, bHigh);
        int result = mk(v, low, high);
        applyMemo.put(key, result);
        return result;
    }

    @Override
    public int and(int a, int b) {
        return apply(OP_AND, a, b);
    }

    @Override
    public int or(int a, int b) {
        return apply(OP_OR, a, b);
    }

    @Override
    public int xor(int a, int b) {
        return apply(OP_XOR, a, b);
    }

    @Override
    public boolean evaluate(int root, boolean[] assignment) {
        int node = root;
        while (node != Types.BDD_FALSE && node != Types.BDD_TRUE) {
            int v = nodes.get(node).variable;
            if (v < 0 || v >= assignment.length) {
                return false;
            }
            node = assignment[v] ? nodes.get(node).high : nodes.get(node).low;
        }
        return node == Types.BDD_TRUE;
    }

    private long sat(int node, int level) {
        if (node == Types.BDD_FALSE) return 0L;
        if (node == Types.BDD_TRUE) {
            return level >= n ? 1L : 1L << (n - level);
        }
        SatKey key = new SatKey(node, level);
        Long cached = satMemo.get(key);
        if (cached != null) {
            return cached;
        }
        Node current = nodes.get(node);
        int free = Math.max(current.variable - level, 0);
        long low = sat(current.low, current.variable + 1);
        long high = sat(current.high, current.variable + 1);
        long result = (low + high) << free;
        satMemo.put(key, result);
        return result;
    }

    @Override
    public long satCount(int root) {
        return sat(root, 0);
    }

    @Override
    public int nodeCount() {
        return nodes.size();
    }

    public Types.BddStats stats() {
        return new Types.BddStats(nodes.size(), n);
    }
}
