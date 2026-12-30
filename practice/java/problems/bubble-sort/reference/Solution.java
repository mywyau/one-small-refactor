class Solution {
    public void bubbleSort(int[] nums) {
        for (int end = nums.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int index = 0; index < end; index++) {
                if (nums[index] > nums[index + 1]) {
                    int value = nums[index];
                    nums[index] = nums[index + 1];
                    nums[index + 1] = value;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
