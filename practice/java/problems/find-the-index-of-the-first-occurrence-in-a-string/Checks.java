class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(3, solution.strStr("cababc", "abc"));
        expect(4, solution.strStr("mississippi", "issip"));
        expect(-1, solution.strStr("aaaaa", "b"));
        expect(0, solution.strStr("test", ""));
        expect(2, solution.strStr("ababababca", "abababca"));
    }
}
