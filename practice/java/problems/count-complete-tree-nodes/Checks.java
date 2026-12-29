class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(6, solution.countNodes(tree(1, tree(2, tree(4), tree(5)), tree(3, tree(6), null))));
        expect(3, solution.countNodes(tree(1, tree(2), tree(3))));
        expect(2, solution.countNodes(tree(2, tree(1), null)));
        expect(0, solution.countNodes(null));
    }
}
