class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(11, solution.maxProfit(new int[]{2, 7, 3, 9, 4}));
        expect(0, solution.maxProfit(new int[]{9, 8, 5, 1}));
        expect(4, solution.maxProfit(new int[]{1, 2, 3, 5}));
        expect(10, solution.maxProfit(new int[]{4, 2, 6, 1, 7}));
    }
}
