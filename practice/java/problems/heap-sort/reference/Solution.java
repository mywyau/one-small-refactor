class Solution {
    public void heapSort(int[] nums) {
        for (int root = nums.length / 2 - 1; root >= 0; root--) {
            siftDown(nums, root, nums.length);
        }
        for (int end = nums.length - 1; end > 0; end--) {
            swap(nums, 0, end);
            siftDown(nums, 0, end);
        }
    }

    private void siftDown(int[] nums, int root, int size) {
        while (root < size / 2) {
            int child = root * 2 + 1;
            if (child + 1 < size && nums[child + 1] > nums[child]) child++;
            if (nums[root] >= nums[child]) return;
            swap(nums, root, child);
            root = child;
        }
    }

    private void swap(int[] nums, int left, int right) {
        int value = nums[left];
        nums[left] = nums[right];
        nums[right] = value;
    }
}
