class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(6, solution.minPathSum(new int[][]{new int[]{1, 8, 2}, new int[]{2, 1, 9}, new int[]{4, 1, 1}}));
        expect(9, solution.minPathSum(new int[][]{new int[]{2, 4, 3}}));
        expect(13, solution.minPathSum(new int[][]{new int[]{4}, new int[]{2}, new int[]{7}}));
        expect(0, solution.minPathSum(new int[][]{new int[]{0}}));
    }
}
