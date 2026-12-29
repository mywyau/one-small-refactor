class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(2, solution.minMutation("AACCGGTT", "AAACGGTA", new String[]{"AACCGGTA", "AAACGGTA"}));
        expect(-1, solution.minMutation("AAAAAAAA", "CCCCCCCC", new String[]{"CAAAAAAA", "CCAAAAAA"}));
        expect(1, solution.minMutation("AACCGGTT", "AACCGGTA", new String[]{"AACCGGTA"}));
        expect(-1, solution.minMutation("AAAACCCC", "CCCCCCCC", new String[]{"AAAACCCA"}));
    }
}
