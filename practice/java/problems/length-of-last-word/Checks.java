class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(8, solution.lengthOfLastWord("   one  small refactor  "));
        expect(5, solution.lengthOfLastWord("swift"));
        expect(1, solution.lengthOfLastWord("a b"));
        expect(4, solution.lengthOfLastWord("word   "));
    }
}
