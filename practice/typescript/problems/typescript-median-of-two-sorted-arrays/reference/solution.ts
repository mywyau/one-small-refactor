export class Solution {
  findMedianSortedArrays(nums1: number[], nums2: number[]): number {
    if (nums1.length > nums2.length) {
      return this.findMedianSortedArrays(nums2, nums1);
    }
    const leftSize: number = Math.trunc((nums1.length + nums2.length + 1) / 2);
    let low: number = 0;
    let high: number = nums1.length;
    while (low <= high) {
      const partition1: number = low + Math.trunc((high - low) / 2);
      const partition2: number = leftSize - partition1;
      let left1: number = -2147483647 - 1;
      let left2: number = -2147483647 - 1;
      let right1: number = 2147483647;
      let right2: number = 2147483647;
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
        const lower: number = Math.max(left1, left2);
        if ((nums1.length + nums2.length) % 2 !== 0) {
          return lower;
        }
        const upper: number = Math.min(right1, right2);
        return (lower + upper) / 2.0;
      }
    }
    return 0.0;
  }
}
