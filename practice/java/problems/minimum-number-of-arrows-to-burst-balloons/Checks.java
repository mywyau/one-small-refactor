class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(2, solution.findMinArrowShots(new int[][]{new int[]{1, 4}, new int[]{4, 7}, new int[]{8, 10}}));
        expect(2, solution.findMinArrowShots(new int[][]{new int[]{0, 9}, new int[]{2, 3}, new int[]{3, 4}, new int[]{7, 8}}));
        expect(3, solution.findMinArrowShots(new int[][]{new int[]{1, 2}, new int[]{3, 4}, new int[]{5, 6}}));
        expect(0, solution.findMinArrowShots(new int[][]{}));
    }
}
