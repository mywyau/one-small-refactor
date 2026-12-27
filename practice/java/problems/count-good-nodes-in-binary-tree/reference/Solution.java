class Solution {
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return countGood(root, root.val);
    }

    private int countGood(TreeNode root, int highest) {
        if (root == null) {
            return 0;
        }
        int count = 0;
        if (root.val >= highest) {
            count = 1;
        }
        int nextHighest = Math.max(highest, root.val);
        return count + countGood(root.left, nextHighest) + countGood(root.right, nextHighest);
    }
}
