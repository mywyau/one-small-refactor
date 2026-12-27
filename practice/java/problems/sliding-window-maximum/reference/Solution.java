class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (k <= 0 || k > nums.length) {
            return new int[]{};
        }
        int[] result = new int[nums.length - k + 1];
        int[] deque = new int[nums.length];
        int front = 0;
        int back = 0;
        for (int index = 0; index < nums.length; index++) {
            if (front < back && deque[front] <= index - k) {
                front += 1;
            }
            while (front < back && nums[deque[back - 1]] <= nums[index]) {
                back -= 1;
            }
            deque[back] = index;
            back += 1;
            if (index + 1 >= k) {
                result[index - k + 1] = nums[deque[front]];
            }
        }
        return result;
    }
}
