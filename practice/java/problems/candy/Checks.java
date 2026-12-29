class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(7, solution.candy(new int[]{1, 4, 3, 2}));
        expect(3, solution.candy(new int[]{3, 3, 3}));
        expect(9, solution.candy(new int[]{5, 2, 1, 4, 3}));
        expect(1, solution.candy(new int[]{7}));
    }
}
