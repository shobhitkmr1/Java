package treesgraphs;

/**
 * Validates whether a binary tree satisfies the strict Binary Search Tree invariant.
 */
public class ValidateBST {

    public static class TreeNode {
        public final int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long minExclusive, long maxExclusive) {
        if (node == null) {
            return true;
        }
        if (node.val <= minExclusive || node.val >= maxExclusive) {
            return false;
        }
        return validate(node.left, minExclusive, node.val)
                && validate(node.right, node.val, maxExclusive);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        System.out.println("Is valid BST: " + isValidBST(root));
    }
}
