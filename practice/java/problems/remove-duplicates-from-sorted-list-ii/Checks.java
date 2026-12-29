class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(new int[]{2, 4}, values(solution.deleteDuplicates(chain(1, 1, 2, 3, 3, 4))));
        expect(new int[]{}, values(solution.deleteDuplicates(chain(2, 2, 2))));
        expect(new int[]{1, 2, 3}, values(solution.deleteDuplicates(chain(1, 2, 3))));
        expect(new int[]{1, 3}, values(solution.deleteDuplicates(chain(1, 2, 2, 3, 4, 4))));
    }
}
