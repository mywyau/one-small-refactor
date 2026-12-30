class Solution {
    public void selectionSort(int[] nums) {
        for (int start = 0; start < nums.length - 1; start++) {
            int minimum = start;
            for (int index = start + 1; index < nums.length; index++) {
                if (nums[index] < nums[minimum]) minimum = index;
            }
            if (minimum != start) {
                int value = nums[start];
                nums[start] = nums[minimum];
                nums[minimum] = value;
            }
        }
    }
}
