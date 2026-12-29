class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(new int[]{1, 3}, solution.searchRange(new int[]{2, 4, 4, 4, 7}, 4));
        expect(new int[]{-1, -1}, solution.searchRange(new int[]{2, 4, 7}, 6));
        expect(new int[]{-1, -1}, solution.searchRange(new int[]{}, 5));
        expect(new int[]{1, 2}, solution.searchRange(new int[]{0, 2147483647, 2147483647}, 2147483647));
    }
}
