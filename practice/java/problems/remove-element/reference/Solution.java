class Solution {
    public int removeElement(int[] nums, int target) {
        int written = 0;
        for (int value : nums) {
            if (value != target) {
                nums[written] = value;
                written += 1;
            }
        }
        return written;
    }
}
