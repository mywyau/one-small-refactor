class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int leftSize = (nums1.length + nums2.length + 1) / 2;
        int low = 0;
        int high = nums1.length;
        while (low <= high) {
            int partition1 = low + (high - low) / 2;
            int partition2 = leftSize - partition1;
            int left1 = -2147483647 - 1;
            int left2 = -2147483647 - 1;
            int right1 = 2147483647;
            int right2 = 2147483647;
            if (partition1 > 0) {
                left1 = nums1[partition1 - 1];
            }
            if (partition2 > 0) {
                left2 = nums2[partition2 - 1];
            }
            if (partition1 < nums1.length) {
                right1 = nums1[partition1];
            }
            if (partition2 < nums2.length) {
                right2 = nums2[partition2];
            }
            if (left1 > right2) {
                high = partition1 - 1;
            } else if (left2 > right1) {
                low = partition1 + 1;
            } else {
                int lower = Math.max(left1, left2);
                if ((nums1.length + nums2.length) % 2 != 0) {
                    return (double) lower;
                }
                int upper = Math.min(right1, right2);
                return ((double) lower + (double) upper) / 2.0;
            }
        }
        return 0.0;
    }
}
