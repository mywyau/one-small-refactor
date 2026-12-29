class Solution {
    public int getMinimumDifference(TreeNode root) {
        int[] state = new int[]{0, 0, 2147483647};
        visit(root, state);
        return state[2];
    }

    private void visit(TreeNode nodeValue, int[] state) {
        if (nodeValue == null) {
            return;
        }
        visit(nodeValue.left, state);
        if (state[0] == 1) {
            state[2] = Math.min(state[2], nodeValue.val - state[1]);
        }
        state[0] = 1;
        state[1] = nodeValue.val;
        visit(nodeValue.right, state);
    }
}
