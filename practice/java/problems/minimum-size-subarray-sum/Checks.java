class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(3, solution.minSubArrayLen(11, new int[]{1, 2, 3, 4, 5}));
        expect(1, solution.minSubArrayLen(5, new int[]{5, 1}));
        expect(0, solution.minSubArrayLen(9, new int[]{1, 1, 1}));
        expect(2, solution.minSubArrayLen(8, new int[]{4, 4, 3}));
    }
}
