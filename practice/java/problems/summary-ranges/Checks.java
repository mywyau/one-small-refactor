class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(list("-3->-2", "0->1", "5"), solution.summaryRanges(new int[]{-3, -2, 0, 1, 5}));
        expect(list("7"), solution.summaryRanges(new int[]{7}));
        expect(list(), solution.summaryRanges(new int[]{}));
        expect(list("-2147483648", "2147483647"), solution.summaryRanges(new int[]{-2147483648, 2147483647}));
    }
}
