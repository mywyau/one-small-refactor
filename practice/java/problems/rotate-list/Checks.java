class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(new int[]{6, 7, 3, 4, 5}, values(solution.rotateRight(chain(3, 4, 5, 6, 7), 2)));
        expect(new int[]{3, 1, 2}, values(solution.rotateRight(chain(1, 2, 3), 4)));
        expect(new int[]{9}, values(solution.rotateRight(chain(9), 0)));
        expect(new int[]{}, values(solution.rotateRight(null, 13)));
    }
}
