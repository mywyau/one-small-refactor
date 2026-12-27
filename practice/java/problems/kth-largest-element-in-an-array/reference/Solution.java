import java.util.Arrays;

class Solution {
    public int findKthLargest(int[] nums, int k) {
        int[] sortedValues = nums.clone();
        Arrays.sort(sortedValues);
        return sortedValues[sortedValues.length - k];
    }
}
