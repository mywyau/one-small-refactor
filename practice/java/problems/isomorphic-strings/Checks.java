class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.isIsomorphic("paper", "title"));
        expect(false, solution.isIsomorphic("foo", "bar"));
        expect(false, solution.isIsomorphic("ab", "aa"));
        expect(false, solution.isIsomorphic("a", "ax"));
    }
}
