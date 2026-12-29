class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.wordPattern("abba", "red blue blue red"));
        expect(false, solution.wordPattern("abba", "red blue blue green"));
        expect(false, solution.wordPattern("aaaa", "red blue blue red"));
        expect(false, solution.wordPattern("ab", "red red"));
        expect(false, solution.wordPattern("ab", "red"));
    }
}
