class Checks extends ModelChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(new int[]{4, 2, 8, 6, 5}, values(solution.reverseBetween(chain(4, 6, 8, 2, 5), 2, 4)));
        expect(new int[]{3, 2, 1}, values(solution.reverseBetween(chain(1, 2, 3), 1, 3)));
        expect(new int[]{7}, values(solution.reverseBetween(chain(7), 1, 1)));
        expect(new int[]{3, 4, 5}, values(solution.reverseBetween(chain(3, 4, 5), 2, 2)));
    }
}
