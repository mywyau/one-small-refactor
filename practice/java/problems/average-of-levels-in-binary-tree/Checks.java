class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(list(6.0, 5.5, 6.0), solution.averageOfLevels(tree(6, tree(2, tree(4), tree(8)), tree(9))));
        expect(list(-2.0, -2.0), solution.averageOfLevels(tree(-2, tree(-5), tree(1))));
        expect(list(8.0), solution.averageOfLevels(tree(8)));
        expect(list(), solution.averageOfLevels(null));
    }
}
