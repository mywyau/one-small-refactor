class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(13, solution.maxProfit(new int[]{2, 7, 3, 6, 4, 9}));
        expect(4, solution.maxProfit(new int[]{1, 2, 5}));
        expect(0, solution.maxProfit(new int[]{7, 5, 3}));
        expect(0, solution.maxProfit(new int[]{6}));
    }
}
