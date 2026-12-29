class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        nearArray(new double[]{8.0, 0.125, 1.0, -1.0}, solution.calcEquation(list(list("a", "b"), list("b", "c")), new double[]{2.0, 4.0}, list(list("a", "c"), list("c", "a"), list("c", "c"), list("a", "missing"))));
        nearArray(new double[]{-1.0, 0.2}, solution.calcEquation(list(list("p", "q"), list("x", "y")), new double[]{3.0, 5.0}, list(list("p", "y"), list("y", "x"))));
    }

    private static void nearArray(double[] expected, double[] actual) {
        expect(expected.length, actual.length);
        for (int index = 0; index < expected.length; index++) near(expected[index], actual[index]);
    }
}
