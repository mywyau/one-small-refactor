class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(list("go    slow", "and steady"), solution.fullJustify(new String[]{"go", "slow", "and", "steady"}, 10));
        expect(list("a  b c", "long  "), solution.fullJustify(new String[]{"a", "b", "c", "long"}, 6));
        expect(list("alone", "a    "), solution.fullJustify(new String[]{"alone", "a"}, 5));
        expect(list("one two   "), solution.fullJustify(new String[]{"one", "two"}, 10));
    }
}
