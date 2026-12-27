class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int boundary = 0;
        int furthest = 0;
        for (int index = 0; index < nums.length - 1; index++) {
            furthest = Math.max(furthest, index + nums[index]);
            if (index == boundary) {
                jumps += 1;
                boundary = furthest;
            }
        }
        return jumps;
    }
}
