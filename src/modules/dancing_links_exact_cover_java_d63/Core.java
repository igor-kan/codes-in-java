package com.igorkan.modules.dancing_links_exact_cover_java_d63;

import java.util.*;

public final class Core implements Contract {
    private static class Node {
        int row = -1;
        Node left;
        Node right;
        Node up;
        Node down;
        Column head;
    }

    private static final class Column extends Node {
        int count;

        Column(int name) {
            this.row = name;
        }
    }

    private Column root;
    private int[] chosen = new int[0];
    private int chosenCount;

    private static void cover(Column column) {
        column.right.left = column.left;
        column.left.right = column.right;
        for (Node row = column.down; row != column; row = row.down) {
            for (Node node = row.right; node != row; node = node.right) {
                node.down.up = node.up;
                node.up.down = node.down;
                node.head.count--;
            }
        }
    }

    private static void uncover(Column column) {
        for (Node row = column.up; row != column; row = row.up) {
            for (Node node = row.left; node != row; node = node.left) {
                node.head.count++;
                node.down.up = node;
                node.up.down = node;
            }
        }
        column.right.left = column;
        column.left.right = column;
    }

    private boolean search() {
        if (root.right == root) {
            return true;
        }
        Column best = (Column) root.right;
        for (Node node = root.right; node != root; node = node.right) {
            Column column = (Column) node;
            if (column.count < best.count) {
                best = column;
            }
        }
        if (best.count == 0) {
            return false;
        }
        cover(best);
        for (Node row = best.down; row != best; row = row.down) {
            chosen[chosenCount] = row.row;
            chosenCount++;
            for (Node node = row.right; node != row; node = node.right) {
                cover(node.head);
            }
            if (search()) {
                return true;
            }
            for (Node node = row.left; node != row; node = node.left) {
                uncover(node.head);
            }
            chosenCount--;
        }
        uncover(best);
        return false;
    }

    @Override
    public int[] solve(int columns, int[][] rows) {
        if (columns <= 0 || rows == null) {
            throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "invalid exact cover problem");
        }
        root = new Column(-1);
        root.left = root;
        root.right = root;
        root.up = root;
        root.down = root;
        Column[] headers = new Column[columns];
        for (int c = 0; c < columns; c++) {
            Column column = new Column(c);
            column.up = column;
            column.down = column;
            column.left = root.left;
            column.right = root;
            root.left.right = column;
            root.left = column;
            headers[c] = column;
        }
        for (int r = 0; r < rows.length; r++) {
            int[] members = rows[r];
            if (members == null) {
                throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "null row");
            }
            boolean[] seen = new boolean[columns];
            Node first = null;
            for (int c : members) {
                if (c < 0 || c >= columns || seen[c]) {
                    throw new Errors.ModuleException(Errors.ErrorCode.INVALID_INPUT, "bad row member");
                }
                seen[c] = true;
                Column column = headers[c];
                Node node = new Node();
                node.row = r;
                node.head = column;
                node.up = column.up;
                node.down = column;
                column.up.down = node;
                column.up = node;
                column.count++;
                if (first == null) {
                    first = node;
                    node.left = node;
                    node.right = node;
                } else {
                    node.left = first.left;
                    node.right = first;
                    first.left.right = node;
                    first.left = node;
                }
            }
        }
        chosen = new int[rows.length];
        chosenCount = 0;
        if (!search()) {
            return null;
        }
        int[] answer = new int[chosenCount];
        System.arraycopy(chosen, 0, answer, 0, chosenCount);
        java.util.Arrays.sort(answer);
        return answer;
    }
}
