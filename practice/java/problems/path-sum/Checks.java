class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.hasPathSum(tree(4, tree(2, tree(1), null), tree(7, tree(-3), null)), 7));
        expect(false, solution.hasPathSum(tree(4, tree(2, tree(1), null), tree(7, tree(-3), null)), 6));
        expect(false, solution.hasPathSum(null, 0));
        expect(true, solution.hasPathSum(tree(-2, null, tree(-3)), -5));
    }
}
