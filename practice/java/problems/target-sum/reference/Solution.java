class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int value : nums) {
            total += value;
        }
        if (target < -total || target > total || (total + target) % 2 != 0) {
            return 0;
        }
        int positiveSum = (total + target) / 2;
        int[] ways = new int[positiveSum + 1];
        ways[0] = 1;
        for (int value : nums) {
            for (int subtotal = positiveSum; subtotal > value - 1; subtotal--) {
                ways[subtotal] += ways[subtotal - value];
            }
        }
        return ways[positiveSum];
    }
}
