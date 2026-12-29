class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(4, solution.maximalSquare(new char[][]{new char[]{'1', '1', '0'}, new char[]{'1', '1', '1'}, new char[]{'0', '1', '1'}}));
        expect(0, solution.maximalSquare(new char[][]{new char[]{'0', '0'}}));
        expect(9, solution.maximalSquare(new char[][]{new char[]{'1', '1', '1'}, new char[]{'1', '1', '1'}, new char[]{'1', '1', '1'}}));
        expect(1, solution.maximalSquare(new char[][]{new char[]{'1'}}));
    }
}
