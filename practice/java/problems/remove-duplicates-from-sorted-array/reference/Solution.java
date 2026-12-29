class Solution {
    public int removeDuplicates(int[] nums) {
        int written = 0;
        for (int value : nums) {
            if (written == 0 || value != nums[written - 1]) {
                nums[written] = value;
                written += 1;
            }
        }
        return written;
    }
}
