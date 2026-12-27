class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] smallestTails = new int[nums.length];
        int length = 0;
        for (int value : nums) {
            int left = 0;
            int right = length;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (smallestTails[mid] < value) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            smallestTails[left] = value;
            if (left == length) {
                length += 1;
            }
        }
        return length;
    }
}
