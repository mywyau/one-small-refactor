class Solution {
    public boolean canJump(int[] nums) {
        int furthest = 0;
        for (int index = 0; index < nums.length; index++) {
            if (index > furthest) {
                return false;
            }
            furthest = Math.max(furthest, index + nums[index]);
        }
        return true;
    }
}
