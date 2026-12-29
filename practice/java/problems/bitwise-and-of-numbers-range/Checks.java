class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(4, solution.rangeBitwiseAnd(5, 7));
        expect(0, solution.rangeBitwiseAnd(0, 0));
        expect(0, solution.rangeBitwiseAnd(1, 2147483647));
        expect(12, solution.rangeBitwiseAnd(12, 15));
        expect(16, solution.rangeBitwiseAnd(16, 16));
    }
}
