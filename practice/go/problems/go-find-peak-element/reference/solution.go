package exercise

func findPeakElement(nums []int) int {
	var left int = 0
	right := len(nums) - 1
	for left < right {
		middle := left + (right-left)/2
		if nums[middle] < nums[middle+1] {
			left = middle + 1
		} else {
			right = middle
		}
	}
	return left
}
