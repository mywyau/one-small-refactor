class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(7, solution.findMaximizedCapital(2, 0, new int[]{2, 5, 8}, new int[]{0, 1, 7}));
        expect(0, solution.findMaximizedCapital(3, 0, new int[]{3, 4}, new int[]{1, 2}));
        expect(20, solution.findMaximizedCapital(2, 3, new int[]{8, 5, 9}, new int[]{2, 3, 4}));
        expect(2, solution.findMaximizedCapital(1, 2, new int[]{0, 7}, new int[]{0, 4}));
    }
}
