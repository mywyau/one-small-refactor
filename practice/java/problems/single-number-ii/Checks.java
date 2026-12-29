class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(-5, solution.singleNumber(new int[]{2, 7, 7, 2, 2, 7, -5}));
        expect(6, solution.singleNumber(new int[]{4, 4, 4, 6}));
        expect(0, solution.singleNumber(new int[]{-1, -1, -1, 0}));
        expect(9, solution.singleNumber(new int[]{9}));
    }
}
