class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(3, solution.calculate("7 - (2 + (3 - 1))"));
        expect(15, solution.calculate("-(2-5)+12"));
        expect(0, solution.calculate("1-(-2+3)"));
        expect(123, solution.calculate(" 123 "));
        expect(-4, solution.calculate("0-12+8"));
    }
}
