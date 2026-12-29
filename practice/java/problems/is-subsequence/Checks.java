class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.isSubsequence("acd", "abcde"));
        expect(false, solution.isSubsequence("aec", "abcde"));
        expect(true, solution.isSubsequence("", "sample"));
        expect(false, solution.isSubsequence("aaa", "aa"));
    }
}
