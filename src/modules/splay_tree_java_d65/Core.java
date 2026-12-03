package com.igorkan.modules.splay_tree_java_d65;

import java.util.*;

public final class Core implements Contract {
    private static int nodeSize(Types.SplayNode node) {
        return node == null ? 0 : node.size;
    }

    private static void update(Types.SplayNode node) {
        if (node != null) {
            node.size = 1 + nodeSize(node.left) + nodeSize(node.right);
        }
    }

    private static Types.SplayNode rotateRight(Types.SplayNode x) {
        Types.SplayNode y = x.left;
        x.left = y.right;
        y.right = x;
        update(x);
        update(y);
        return y;
    }

    private static Types.SplayNode rotateLeft(Types.SplayNode x) {
        Types.SplayNode y = x.right;
        x.right = y.left;
        y.left = x;
        update(x);
        update(y);
        return y;
    }

    private static Types.SplayNode splay(Types.SplayNode root, long key) {
        if (root == null) {
            return null;
        }
        if (key < root.key) {
            if (root.left != null) {
                if (key < root.left.key) {
                    root.left.left = splay(root.left.left, key);
                    root = rotateRight(root);
                } else if (key > root.left.key) {
                    root.left.right = splay(root.left.right, key);
                    if (root.left.right != null) {
                        root.left = rotateLeft(root.left);
                    }
                }
            }
            return root.left == null ? root : rotateRight(root);
        } else if (key > root.key) {
            if (root.right != null) {
                if (key > root.right.key) {
                    root.right.right = splay(root.right.right, key);
                    root = rotateLeft(root);
                } else if (key < root.right.key) {
                    root.right.left = splay(root.right.left, key);
                    if (root.right.left != null) {
                        root.right = rotateRight(root.right);
                    }
                }
            }
            return root.right == null ? root : rotateLeft(root);
        }
        return root;
    }

    private static Types.SplayNode insertNode(Types.SplayNode root, long key) {
        if (root == null) {
            return new Types.SplayNode(key);
        }
        root = splay(root, key);
        if (root.key == key) {
            return root;
        }
        Types.SplayNode node = new Types.SplayNode(key);
        if (key < root.key) {
            node.left = root.left;
            node.right = root;
            root.left = null;
        } else {
            node.right = root.right;
            node.left = root;
            root.right = null;
        }
        update(root);
        update(node);
        return node;
    }

    @Override
    public Types.SplaySet create() {
        return new Types.SplaySet();
    }

    @Override
    public void insert(Types.SplaySet set, long key) {
        if (set == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "set required");
        }
        if (set.root != null) {
            set.root = splay(set.root, key);
            if (set.root.key == key) {
                return;
            }
        }
        set.root = insertNode(set.root, key);
        set.count++;
    }

    @Override
    public boolean contains(Types.SplaySet set, long key) {
        if (set == null) {
            return false;
        }
        set.root = splay(set.root, key);
        return set.root != null && set.root.key == key;
    }

    @Override
    public boolean remove(Types.SplaySet set, long key) {
        if (set == null) {
            return false;
        }
        set.root = splay(set.root, key);
        if (set.root == null || set.root.key != key) {
            return false;
        }
        if (set.root.left == null) {
            set.root = set.root.right;
        } else {
            Types.SplayNode left = set.root.left;
            left = splay(left, key);
            left.right = set.root.right;
            update(left);
            set.root = left;
        }
        set.count--;
        return true;
    }

    @Override
    public long kthSmallest(Types.SplaySet set, int k) {
        if (set == null || k < 1 || k > nodeSize(set.root)) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "rank out of bounds");
        }
        Types.SplayNode current = set.root;
        while (current != null) {
            int leftSize = nodeSize(current.left);
            if (k == leftSize + 1) {
                set.root = splay(set.root, current.key);
                return current.key;
            }
            if (k <= leftSize) {
                current = current.left;
            } else {
                k -= leftSize + 1;
                current = current.right;
            }
        }
        throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "rank lookup failed");
    }

    @Override
    public int size(Types.SplaySet set) {
        return set == null ? 0 : set.count;
    }
}
