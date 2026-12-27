class Solution {
    public int rob(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return nums[0];
        }
        return Math.max(robRange(nums, 0, nums.length - 1), robRange(nums, 1, nums.length));
    }

    private int robRange(int[] nums, int start, int end) {
        int twoBack = 0;
        int oneBack = 0;
        for (int house = start; house < end; house++) {
            int best = Math.max(oneBack, twoBack + nums[house]);
            twoBack = oneBack;
            oneBack = best;
        }
        return oneBack;
    }
}
