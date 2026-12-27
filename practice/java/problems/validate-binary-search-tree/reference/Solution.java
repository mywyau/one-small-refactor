class Solution {
    public boolean isValidBST(TreeNode root) {
        return withinBounds(root, -2147483649L, 2147483648L);
    }

    private boolean withinBounds(TreeNode root, long lower, long upper) {
        if (root == null) {
            return true;
        }
        long value = (long) root.val;
        return lower < value && value < upper && withinBounds(root.left, lower, value) && withinBounds(root.right, value, upper);
    }
}
