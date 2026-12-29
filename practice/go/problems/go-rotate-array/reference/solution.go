package exercise

func rotate(nums []int, k int) {
	if len(nums) == 0 {
		return
	}
	shift := k % len(nums)
	reverseRange(nums, 0, len(nums)-1)
	reverseRange(nums, 0, shift-1)
	reverseRange(nums, shift, len(nums)-1)
}

func reverseRange(nums []int, start int, end int) {
	left := start
	right := end
	for left < right {
		value := nums[left]
		nums[left] = nums[right]
		nums[right] = value
		left += 1
		right -= 1
	}
}
