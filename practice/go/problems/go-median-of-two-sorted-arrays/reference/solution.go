package exercise

func findMedianSortedArrays(nums1 []int, nums2 []int) float64 {
	if len(nums1) > len(nums2) {
		return findMedianSortedArrays(nums2, nums1)
	}
	leftSize := (len(nums1) + len(nums2) + 1) / 2
	var low int = 0
	high := len(nums1)
	for low <= high {
		partition1 := low + (high-low)/2
		partition2 := leftSize - partition1
		left1 := -2147483647 - 1
		left2 := -2147483647 - 1
		var right1 int = 2147483647
		var right2 int = 2147483647
		if partition1 > 0 {
			left1 = nums1[partition1-1]
		}
		if partition2 > 0 {
			left2 = nums2[partition2-1]
		}
		if partition1 < len(nums1) {
			right1 = nums1[partition1]
		}
		if partition2 < len(nums2) {
			right2 = nums2[partition2]
		}
		if left1 > right2 {
			high = partition1 - 1
		} else if left2 > right1 {
			low = partition1 + 1
		} else {
			lower := max(left1, left2)
			if (len(nums1)+len(nums2))%2 != 0 {
				return float64(lower)
			}
			upper := min(right1, right2)
			return (float64(lower) + float64(upper)) / 2.0
		}
	}
	return 0.0
}
