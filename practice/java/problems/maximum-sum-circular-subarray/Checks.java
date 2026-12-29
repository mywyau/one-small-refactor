class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(10, solution.maxSubarraySumCircular(new int[]{5, -3, 5}));
        expect(-2, solution.maxSubarraySumCircular(new int[]{-4, -2, -8}));
        expect(3, solution.maxSubarraySumCircular(new int[]{1, -2, 3, -2}));
        expect(4, solution.maxSubarraySumCircular(new int[]{4}));
    }
}
