package exercise

func minSubArrayLen(target int, nums []int) int {
	best := len(nums) + 1
	var left int = 0
	var total int = 0
	for right := 0; right < len(nums); right++ {
		total += nums[right]
		for total >= target {
			best = min(best, right-left+1)
			total -= nums[left]
			left += 1
		}
	}
	if best > len(nums) {
		return 0
	}
	return best
}
