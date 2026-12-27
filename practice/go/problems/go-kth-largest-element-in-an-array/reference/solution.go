package exercise

import "slices"

func findKthLargest(nums []int, k int) int {
	sortedValues := slices.Clone(nums)
	slices.Sort(sortedValues)
	return sortedValues[len(sortedValues)-k]
}
