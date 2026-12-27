class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return null;
        }
        int low = Math.min(p.val, q.val);
        int high = Math.max(p.val, q.val);
        TreeNode current = root;
        while (current != null) {
            if (current.val < low) {
                current = current.right;
            } else if (current.val > high) {
                current = current.left;
            } else {
                return current;
            }
        }
        return null;
    }
}
