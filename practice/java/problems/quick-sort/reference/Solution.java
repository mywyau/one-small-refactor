class Solution {
    public void quickSort(int[] nums) {
        sortRange(nums, 0, nums.length - 1);
    }

    private void sortRange(int[] nums, int low, int high) {
        while (low < high) {
            int pivot = nums[low + (high - low) / 2];
            int less = low;
            int index = low;
            int greater = high;

            while (index <= greater) {
                if (nums[index] < pivot) {
                    swap(nums, less, index);
                    less++;
                    index++;
                } else if (nums[index] > pivot) {
                    swap(nums, index, greater);
                    greater--;
                } else {
                    index++;
                }
            }

            // Recurse into the smaller side to keep the call stack shallow.
            if (less - low < high - greater) {
                sortRange(nums, low, less - 1);
                low = greater + 1;
            } else {
                sortRange(nums, greater + 1, high);
                high = less - 1;
            }
        }
    }

    private void swap(int[] nums, int left, int right) {
        int value = nums[left];
        nums[left] = nums[right];
        nums[right] = value;
    }
}
