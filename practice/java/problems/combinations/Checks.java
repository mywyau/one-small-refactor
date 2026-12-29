class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        anyOrder(list(list(1, 2), list(1, 3), list(1, 4), list(2, 3), list(2, 4), list(3, 4)), solution.combine(4, 2));
        anyOrder(list(list(1, 2, 3)), solution.combine(3, 3));
        anyOrder(list(list(1), list(2), list(3)), solution.combine(3, 1));
    }
}
