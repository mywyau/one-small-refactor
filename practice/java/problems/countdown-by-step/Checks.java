class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(ints(8, 5, 2), solution.countdown(8, 3));
        expect(ints(6, 3, 0), solution.countdown(6, 3));
        expect(ints(0), solution.countdown(0, 4));
        expect(ints(4), solution.countdown(4, 9));
        expect(ints(3, 2, 1, 0), solution.countdown(3, 1));
    }
}
