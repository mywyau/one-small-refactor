class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(new int[]{1, 2, 3, 5, 4, 3}, values(solution.partition(chain(3, 5, 1, 4, 2, 3), 3)));
        expect(new int[]{2, 4}, values(solution.partition(chain(4, 2), 3)));
        expect(new int[]{0}, values(solution.partition(chain(0), 0)));
        expect(new int[]{}, values(solution.partition(null, 3)));
    }
}
