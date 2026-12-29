class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(list(list(4), list(7, 2), list(1, 3, 5, 9)), solution.zigzagLevelOrder(tree(4, tree(2, tree(1), tree(3)), tree(7, tree(5), tree(9)))));
        expect(list(list(1), list(2), list(3, 4)), solution.zigzagLevelOrder(tree(1, null, tree(2, tree(3), tree(4)))));
        expect(list(), solution.zigzagLevelOrder(null));
        expect(list(list(8)), solution.zigzagLevelOrder(tree(8)));
    }
}
