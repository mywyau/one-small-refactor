class Solution {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        TreeNode left = root;
        TreeNode right = root;
        int leftDepth = 0;
        int rightDepth = 0;
        while (left != null) {
            leftDepth += 1;
            left = left.left;
        }
        while (right != null) {
            rightDepth += 1;
            right = right.right;
        }
        if (leftDepth == rightDepth) {
            return (1 << leftDepth) - 1;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
