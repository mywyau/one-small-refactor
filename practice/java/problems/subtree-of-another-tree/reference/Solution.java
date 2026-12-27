class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) {
            return true;
        }
        if (root == null) {
            return false;
        }
        return sameTree(root, subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    private boolean sameTree(TreeNode first, TreeNode second) {
        if (first == null || second == null) {
            return first == second;
        }
        return first.val == second.val && sameTree(first.left, second.left) && sameTree(first.right, second.right);
    }
}
