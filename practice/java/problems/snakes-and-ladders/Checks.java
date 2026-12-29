class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(1, solution.snakesAndLadders(new int[][]{new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, 9, -1}}));
        expect(2, solution.snakesAndLadders(new int[][]{new int[]{-1, -1, -1}, new int[]{-1, -1, -1}, new int[]{-1, -1, -1}}));
        expect(1, solution.snakesAndLadders(new int[][]{new int[]{-1, 1}, new int[]{1, -1}}));
        expect(-1, solution.snakesAndLadders(new int[][]{new int[]{1, 1, -1}, new int[]{1, 1, 1}, new int[]{-1, 1, 1}}));
    }
}
