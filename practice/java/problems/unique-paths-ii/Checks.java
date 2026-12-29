class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(2, solution.uniquePathsWithObstacles(new int[][]{new int[]{0, 0, 0}, new int[]{0, 1, 0}, new int[]{0, 0, 0}}));
        expect(0, solution.uniquePathsWithObstacles(new int[][]{new int[]{1, 0}, new int[]{0, 0}}));
        expect(0, solution.uniquePathsWithObstacles(new int[][]{new int[]{0, 0}, new int[]{0, 1}}));
        expect(3, solution.uniquePathsWithObstacles(new int[][]{new int[]{0, 0, 0}, new int[]{0, 0, 0}}));
    }
}
