class Solution {
    public int maxPathSum(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int[] best = new int[]{root.val};
        maxBranch(root, best);
        return best[0];
    }

    private int maxBranch(TreeNode root, int[] best) {
        if (root == null) {
            return 0;
        }
        int left = Math.max(0, maxBranch(root.left, best));
        int right = Math.max(0, maxBranch(root.right, best));
        best[0] = Math.max(best[0], left + root.val + right);
        return root.val + Math.max(left, right);
    }
}
