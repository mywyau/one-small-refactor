class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(4, solution.maxPoints(new int[][]{new int[]{0, 0}, new int[]{2, 2}, new int[]{-2, -2}, new int[]{4, 4}, new int[]{1, 3}}));
        expect(3, solution.maxPoints(new int[][]{new int[]{3, 0}, new int[]{3, 5}, new int[]{3, -6}, new int[]{4, 2}}));
        expect(3, solution.maxPoints(new int[][]{new int[]{1, 4}, new int[]{5, 4}, new int[]{9, 4}, new int[]{3, 9}}));
        expect(1, solution.maxPoints(new int[][]{new int[]{1, 1}}));
    }
}
