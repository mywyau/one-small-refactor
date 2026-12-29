class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(new int[]{-3, -3, 0, 4, 6}, values(solution.sortList(chain(6, -3, 4, 0, -3))));
        expect(new int[]{1, 2}, values(solution.sortList(chain(2, 1))));
        expect(new int[]{4}, values(solution.sortList(chain(4))));
        expect(new int[]{}, values(solution.sortList(null)));
    }
}
