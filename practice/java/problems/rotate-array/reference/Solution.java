class Solution {
    public void rotate(int[] nums, int k) {
        if (nums.length == 0) {
            return;
        }
        int shift = k % nums.length;
        reverseRange(nums, 0, nums.length - 1);
        reverseRange(nums, 0, shift - 1);
        reverseRange(nums, shift, nums.length - 1);
    }

    private void reverseRange(int[] nums, int start, int end) {
        int left = start;
        int right = end;
        while (left < right) {
            int value = nums[left];
            nums[left] = nums[right];
            nums[right] = value;
            left += 1;
            right -= 1;
        }
    }
}
