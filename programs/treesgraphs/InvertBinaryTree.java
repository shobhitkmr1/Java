package treesgraphs;

/**
 * Mirrors (inverts) a binary tree by recursively swapping left and right subtrees.
 */
public class InvertBinaryTree {

    public static class TreeNode {
        public final int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static TreeNode invert(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode tmp = root.left;
        root.left = invert(root.right);
        root.right = invert(tmp);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        invert(root);
        System.out.println("Inverted left=" + root.left.val + ", right=" + root.right.val);
    }
}
