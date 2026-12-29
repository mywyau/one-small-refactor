class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect("AEIBDFHJCG", solution.convert("ABCDEFGHIJ", 3));
        expect("AGBFCED", solution.convert("ABCDEFG", 4));
        expect("solo", solution.convert("solo", 1));
        expect("tiny", solution.convert("tiny", 9));
    }
}
