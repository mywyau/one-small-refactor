class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        var input1 = new int[]{4, -1, 2, 7, 9};
        solution.rotate(input1, 2);
        expect(new int[]{7, 9, 4, -1, 2}, input1);
        var input2 = new int[]{8, 5, 1};
        solution.rotate(input2, 4);
        expect(new int[]{1, 8, 5}, input2);
        var input3 = new int[]{3, 9};
        solution.rotate(input3, 0);
        expect(new int[]{3, 9}, input3);
        var input4 = new int[]{};
        solution.rotate(input4, 8);
        expect(new int[]{}, input4);
    }
}
