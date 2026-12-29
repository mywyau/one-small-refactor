class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(2, solution.findPeakElement(new int[]{1, 4, 8, 6, 3}));
        expect(0, solution.findPeakElement(new int[]{9, 5, 1}));
        expect(2, solution.findPeakElement(new int[]{2, 5, 10}));
        expect(0, solution.findPeakElement(new int[]{7}));
    }
}
