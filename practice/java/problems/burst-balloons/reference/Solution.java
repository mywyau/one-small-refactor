class Solution {
    public int maxCoins(int[] nums) {
        int[] balloons = new int[nums.length + 2];
        balloons[0] = 1;
        balloons[balloons.length - 1] = 1;
        for (int i = 0; i < nums.length; i++) {
            balloons[i + 1] = nums[i];
        }
        int[][] best = new int[balloons.length][balloons.length];
        for (int gap = 2; gap < balloons.length; gap++) {
            for (int left = 0; left < balloons.length - gap; left++) {
                int right = left + gap;
                for (int last = left + 1; last < right; last++) {
                    int coins = balloons[left] * balloons[last] * balloons[right];
                    int total = best[left][last] + coins + best[last][right];
                    best[left][right] = Math.max(best[left][right], total);
                }
            }
        }
        return best[0][balloons.length - 1];
    }
}
