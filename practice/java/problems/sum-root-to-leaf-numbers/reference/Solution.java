class Solution {
    public int sumNumbers(TreeNode root) {
        return sumPaths(root, 0);
    }

    private int sumPaths(TreeNode root, int prefixValue) {
        if (root == null) {
            return 0;
        }
        int value = 10 * prefixValue + root.val;
        if (root.left == null && root.right == null) {
            return value;
        }
        return sumPaths(root.left, value) + sumPaths(root.right, value);
    }
}
