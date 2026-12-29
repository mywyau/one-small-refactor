class Checks extends PracticeChecks {
    public static void main(String[] args) {
        Solution solution = new Solution();
        expect(true, solution.containsNearbyDuplicate(new int[]{2, 9, 2, 3}, 2));
        expect(false, solution.containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 2));
        expect(true, solution.containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));
        expect(false, solution.containsNearbyDuplicate(new int[]{6, 6}, 0));
    }
}
