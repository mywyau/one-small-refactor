class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxEnding = nums[0];
        int minEnding = nums[0];
        int largest = nums[0];
        int smallest = nums[0];
        int total = nums[0];
        for (int index = 1; index < nums.length; index++) {
            int value = nums[index];
            maxEnding = Math.max(value, maxEnding + value);
            minEnding = Math.min(value, minEnding + value);
            largest = Math.max(largest, maxEnding);
            smallest = Math.min(smallest, minEnding);
            total += value;
        }
        if (largest <= 0) {
            return largest;
        }
        return Math.max(largest, total - smallest);
    }
}
