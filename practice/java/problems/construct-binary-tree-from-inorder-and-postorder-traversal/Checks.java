class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        treeEq(tree(5, tree(2, tree(-1), tree(3)), tree(8)), solution.buildTree(new int[]{-1, 2, 3, 5, 8}, new int[]{-1, 3, 2, 8, 5}));
        treeEq(tree(3, tree(2, tree(1), null), null), solution.buildTree(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
        treeEq(tree(9), solution.buildTree(new int[]{9}, new int[]{9}));
        treeEq(null, solution.buildTree(new int[]{}, new int[]{}));
    }
}
