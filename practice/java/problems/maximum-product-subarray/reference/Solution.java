class Solution {
    public int maxProduct(int[] nums) {
        int smallest = nums[0];
        int largest = nums[0];
        int best = nums[0];
        for (int index = 1; index < nums.length; index++) {
            int value = nums[index];
            int withSmallest = smallest * value;
            int withLargest = largest * value;
            smallest = Math.min(value, Math.min(withSmallest, withLargest));
            largest = Math.max(value, Math.max(withSmallest, withLargest));
            best = Math.max(best, largest);
        }
        return best;
    }
}
