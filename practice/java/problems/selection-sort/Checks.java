class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        check(solution, ints(4, 2, 5, 1), ints(1, 2, 4, 5));
        check(solution, ints(3, -1, 3, 0, -1), ints(-1, -1, 0, 3, 3));
        check(solution, ints(-4, -2, 0, 2, 4), ints(-4, -2, 0, 2, 4));
        check(solution, ints(7, 6, 3, 1, -2, -5), ints(-5, -2, 1, 3, 6, 7));
        check(solution, ints(9, 9, 9, 9), ints(9, 9, 9, 9));
        check(solution, ints(-7), ints(-7));
        check(solution, ints(), ints());
    }

    private static void check(Solution solution, int[] nums, int[] expected) {
        solution.selectionSort(nums);
        expect(expected, nums);
    }
}
