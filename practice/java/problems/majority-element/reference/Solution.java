class Solution {
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int balance = 0;
        for (int value : nums) {
            if (balance == 0) {
                candidate = value;
            }
            if (value == candidate) {
                balance += 1;
            } else {
                balance -= 1;
            }
        }
        return candidate;
    }
}
