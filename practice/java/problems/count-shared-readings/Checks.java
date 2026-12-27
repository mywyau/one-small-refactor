class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] first = ints(1, 3, 7, 9);
        int[] second = ints(2, 3, 9, 10);
        expect(2, solution.countSharedReadings(first, second));
        expect(ints(1, 3, 7, 9), first);
        expect(ints(2, 3, 9, 10), second);
        expect(0, solution.countSharedReadings(ints(), ints(1, 2)));
        expect(0, solution.countSharedReadings(ints(1, 2), ints()));
        expect(0, solution.countSharedReadings(ints(1, 2), ints(3, 4)));
        expect(3, solution.countSharedReadings(ints(-5, -2, 0, 4), ints(-5, -3, 0, 3, 4)));
        expect(1, solution.countSharedReadings(ints(7), ints(7)));
        expect(1, solution.countSharedReadings(ints(1, 2, 3), ints(3)));
    }
}
