class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(2, solution.searchInsert(new int[]{2, 4, 7, 9}, 7));
        expect(2, solution.searchInsert(new int[]{2, 4, 7, 9}, 5));
        expect(0, solution.searchInsert(new int[]{2, 4, 7, 9}, 1));
        expect(4, solution.searchInsert(new int[]{2, 4, 7, 9}, 12));
    }
}
