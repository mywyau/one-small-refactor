class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(0, solution.countEntries(strings()));
        expect(0, solution.countEntries(strings("push", "push")));
        expect(1, solution.countEntries(strings("coin", "coin", "push", "push")));
        expect(2, solution.countEntries(strings("coin", "push", "coin", "push")));
        expect(1, solution.countEntries(strings("coin", "push", "push", "coin", "reset", "push")));
        expect(1, solution.countEntries(strings("coin", "noise", "push")));
    }
}
