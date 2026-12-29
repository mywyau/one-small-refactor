class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.canConstruct("aab", "baca"));
        expect(false, solution.canConstruct("aa", "bac"));
        expect(true, solution.canConstruct("abc", "cba"));
        expect(true, solution.canConstruct("", "word"));
    }
}
