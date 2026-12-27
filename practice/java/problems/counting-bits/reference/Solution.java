class Solution {
    public int[] countBits(int n) {
        int[] counts = new int[n + 1];
        for (int value = 1; value < n + 1; value++) {
            counts[value] = counts[value / 2] + value % 2;
        }
        return counts;
    }
}
