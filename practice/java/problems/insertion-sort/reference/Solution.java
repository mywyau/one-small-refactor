class Solution {
    public void insertionSort(int[] nums) {
        for (int index = 1; index < nums.length; index++) {
            int value = nums[index];
            int position = index;
            while (position > 0 && nums[position - 1] > value) {
                nums[position] = nums[position - 1];
                position--;
            }
            nums[position] = value;
        }
    }
}
