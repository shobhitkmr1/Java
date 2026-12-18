package oopds;

import java.util.ArrayList;
import java.util.List;

/**
 * Binary Search Tree supporting insertion, lookup, and sorted in-order traversal.
 */
public class BinarySearchTree {

    private static class Node {
        final int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insertNode(root, value);
    }

    private Node insertNode(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insertNode(node.left, value);
        } else if (value > node.value) {
            node.right = insertNode(node.right, value);
        }
        return node;
    }

    public boolean contains(int value) {
        Node cur = root;
        while (cur != null) {
            if (value == cur.value) return true;
            cur = value < cur.value ? cur.left : cur.right;
        }
        return false;
    }

    public List<Integer> inOrder() {
        List<Integer> out = new ArrayList<>();
        traverseInOrder(root, out);
        return out;
    }

    private void traverseInOrder(Node node, List<Integer> out) {
        if (node == null) return;
        traverseInOrder(node.left, out);
        out.add(node.value);
        traverseInOrder(node.right, out);
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) bst.insert(v);
        System.out.println("In-order: " + bst.inOrder() + ", Contains 40: " + bst.contains(40));
    }
}
