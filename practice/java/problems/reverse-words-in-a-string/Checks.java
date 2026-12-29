class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("speak then listen", solution.reverseWords("  listen   then speak "));
        expect("word", solution.reverseWords("word"));
        expect("second first", solution.reverseWords("first   second"));
        expect("c b a", solution.reverseWords(" a b c "));
    }
}
