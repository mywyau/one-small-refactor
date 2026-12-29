class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = tree(9, tree(3, tree(1), tree(5)), tree(12, tree(10), tree(15)));
        expect(true, find(input1, 9) == solution.lowestCommonAncestor(input1, find(input1, 1), find(input1, 15)));
        var input2 = tree(9, tree(3, tree(1), tree(5)), tree(12, tree(10), tree(15)));
        expect(true, find(input2, 3) == solution.lowestCommonAncestor(input2, find(input2, 3), find(input2, 5)));
        var input3 = tree(1, null, tree(2, null, tree(3)));
        expect(true, find(input3, 2) == solution.lowestCommonAncestor(input3, find(input3, 2), find(input3, 3)));
    }

    private static TreeNode find(TreeNode root, int value) {
        if (root == null || root.val == value) return root;
        TreeNode left = find(root.left, value);
        return left != null ? left : find(root.right, value);
    }
}
