package exercise

import "testing"

func TestMergeSortedArray(t *testing.T) {
	checkMerge(t, []int{-3, 2, 2, 0, 0}, 3, []int{-1, 2}, 2, []int{-3, -1, 2, 2, 2})
	checkMerge(t, []int{0, 0, 0}, 0, []int{-2, 0, 4}, 3, []int{-2, 0, 4})
	checkMerge(t, []int{-4, 0, 7}, 3, []int{}, 0, []int{-4, 0, 7})
	checkMerge(t, []int{5, 8, 0, 0}, 2, []int{1, 2}, 2, []int{1, 2, 5, 8})
	checkMerge(t, []int{-2, 0, 0, 0}, 2, []int{0, 5}, 2, []int{-2, 0, 0, 5})
}

func checkMerge(t *testing.T, nums1 []int, m int, nums2 []int, n int, expected []int) {
	t.Helper()
	merge(nums1, m, nums2, n)
	expect(t, expected, nums1)
}
