class Solution {
    public int removeDuplicates(int[] nums) {
        int written = 0;
        for (int value : nums) {
            if (written < 2 || value != nums[written - 2]) {
                nums[written] = value;
                written += 1;
            }
        }
        return written;
    }
}
