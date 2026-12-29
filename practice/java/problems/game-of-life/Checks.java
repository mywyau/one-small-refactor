class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = new int[][]{new int[]{0, 1, 0}, new int[]{0, 1, 0}, new int[]{0, 1, 0}};
        solution.gameOfLife(input1);
        expect(new int[][]{new int[]{0, 0, 0}, new int[]{1, 1, 1}, new int[]{0, 0, 0}}, input1);
        var input2 = new int[][]{new int[]{1, 1}, new int[]{1, 1}};
        solution.gameOfLife(input2);
        expect(new int[][]{new int[]{1, 1}, new int[]{1, 1}}, input2);
        var input3 = new int[][]{new int[]{1}};
        solution.gameOfLife(input3);
        expect(new int[][]{new int[]{0}}, input3);
        var input4 = new int[][]{new int[]{1, 0}, new int[]{1, 1}};
        solution.gameOfLife(input4);
        expect(new int[][]{new int[]{1, 1}, new int[]{1, 1}}, input4);
    }
}
