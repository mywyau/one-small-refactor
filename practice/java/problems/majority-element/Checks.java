class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(5, solution.majorityElement(new int[]{5, 8, 5, 6, 5, 5, 9}));
        expect(-3, solution.majorityElement(new int[]{-3}));
        expect(2, solution.majorityElement(new int[]{1, 2, 2}));
        expect(4, solution.majorityElement(new int[]{4, 4, 1, 1, 4}));
    }
}
