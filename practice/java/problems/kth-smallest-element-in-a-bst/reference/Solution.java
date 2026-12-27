class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] remaining = new int[]{k};
        TreeNode result = selectNode(root, remaining);
        if (result == null) {
            return 0;
        }
        return result.val;
    }

    private TreeNode selectNode(TreeNode root, int[] remaining) {
        if (root == null) {
            return null;
        }
        TreeNode left = selectNode(root.left, remaining);
        if (left != null) {
            return left;
        }
        remaining[0] -= 1;
        if (remaining[0] == 0) {
            return root;
        }
        return selectNode(root.right, remaining);
    }
}
