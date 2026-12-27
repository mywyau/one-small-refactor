package exercise

func rob(nums []int) int {
	if len(nums) == 0 {
		return 0
	}
	if len(nums) == 1 {
		return nums[0]
	}
	return max(robRange(nums, 0, len(nums)-1), robRange(nums, 1, len(nums)))
}

func robRange(nums []int, start int, end int) int {
	var twoBack int = 0
	var oneBack int = 0
	for house := start; house < end; house++ {
		best := max(oneBack, twoBack+nums[house])
		twoBack = oneBack
		oneBack = best
	}
	return oneBack
}
