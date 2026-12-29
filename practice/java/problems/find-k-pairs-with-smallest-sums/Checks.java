class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        rowsAny(new int[][]{new int[]{1, 2}, new int[]{1, 4}, new int[]{5, 2}}, solution.kSmallestPairs(new int[]{1, 5, 9}, new int[]{2, 4, 10}, 3));
        rowsAny(new int[][]{new int[]{1, 0}, new int[]{1, 0}}, solution.kSmallestPairs(new int[]{1, 1, 2}, new int[]{0, 3}, 2));
        rowsAny(new int[][]{new int[]{-2, -1}, new int[]{-2, 3}, new int[]{2, -1}, new int[]{2, 3}}, solution.kSmallestPairs(new int[]{-2, 2}, new int[]{-1, 3}, 4));
    }
}
