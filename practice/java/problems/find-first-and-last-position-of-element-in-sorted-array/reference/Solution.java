class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = boundary(nums, target, false);
        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        return new int[]{first, boundary(nums, target, true) - 1};
    }

    private int boundary(int[] nums, int target, boolean afterEqual) {
        int left = 0;
        int right = nums.length;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (nums[middle] < target || afterEqual && nums[middle] == target) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left;
    }
}
