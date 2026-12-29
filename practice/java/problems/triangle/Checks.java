class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(6, solution.minimumTotal(list(list(3), list(2, 6), list(8, -1, 4), list(7, 2, 5, 1))));
        expect(-9, solution.minimumTotal(list(list(-9))));
        expect(-3, solution.minimumTotal(list(list(0), list(4, -3), list(2, 0, 9))));
    }
}
