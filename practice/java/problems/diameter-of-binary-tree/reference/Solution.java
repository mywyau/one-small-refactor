class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        int[] longest = new int[1];
        height(root, longest);
        return longest[0];
    }

    private int height(TreeNode root, int[] longest) {
        if (root == null) {
            return 0;
        }
        int left = height(root.left, longest);
        int right = height(root.right, longest);
        longest[0] = Math.max(longest[0], left + right);
        return 1 + Math.max(left, right);
    }
}
