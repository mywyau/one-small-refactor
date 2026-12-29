class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(1, solution.totalNQueens(1));
        expect(0, solution.totalNQueens(2));
        expect(2, solution.totalNQueens(4));
        expect(10, solution.totalNQueens(5));
        expect(92, solution.totalNQueens(8));
    }
}
