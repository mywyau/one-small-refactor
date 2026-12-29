class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(3, solution.hIndex(new int[]{7, 1, 4, 0, 4}));
        expect(1, solution.hIndex(new int[]{1, 1, 3}));
        expect(0, solution.hIndex(new int[]{0, 0}));
        expect(2, solution.hIndex(new int[]{50, 60}));
    }
}
