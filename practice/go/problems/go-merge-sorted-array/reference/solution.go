package exercise

func merge(nums1 []int, m int, nums2 []int, n int) {
	left := m - 1
	right := n - 1
	write := m + n - 1

	for right >= 0 {
		if left >= 0 && nums1[left] > nums2[right] {
			nums1[write] = nums1[left]
			left--
		} else {
			nums1[write] = nums2[right]
			right--
		}
		write--
	}
}
