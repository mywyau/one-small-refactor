class Checks extends PracticeChecks {
    public static void main(String[] args) {
        check(ints(-3, 2, 2, 0, 0), 3, ints(-1, 2), 2, ints(-3, -1, 2, 2, 2));
        check(ints(0, 0, 0), 0, ints(-2, 0, 4), 3, ints(-2, 0, 4));
        check(ints(-4, 0, 7), 3, ints(), 0, ints(-4, 0, 7));
        check(ints(5, 8, 0, 0), 2, ints(1, 2), 2, ints(1, 2, 5, 8));
        check(ints(-2, 0, 0, 0), 2, ints(0, 5), 2, ints(-2, 0, 0, 5));
    }

    private static void check(int[] nums1, int m, int[] nums2, int n, int[] expected) {
        new Solution().merge(nums1, m, nums2, n);
        expect(expected, nums1);
    }
}
