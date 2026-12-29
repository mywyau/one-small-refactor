package exercise

func searchRange(nums []int, target int) []int {
	first := boundary(nums, target, false)
	if first == len(nums) || nums[first] != target {
		return []int{-1, -1}
	}
	return []int{first, boundary(nums, target, true) - 1}
}

func boundary(nums []int, target int, afterEqual bool) int {
	var left int = 0
	right := len(nums)
	for left < right {
		middle := left + (right-left)/2
		if nums[middle] < target || afterEqual && nums[middle] == target {
			left = middle + 1
		} else {
			right = middle
		}
	}
	return left
}
