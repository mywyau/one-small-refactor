class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(11, solution.maxProfit(2, new int[]{2, 7, 3, 9, 4}));
        expect(7, solution.maxProfit(1, new int[]{2, 7, 3, 9, 4}));
        expect(10, solution.maxProfit(9, new int[]{4, 2, 6, 1, 7}));
        expect(0, solution.maxProfit(0, new int[]{2, 8}));
        expect(0, solution.maxProfit(2, new int[]{6}));
    }
}
