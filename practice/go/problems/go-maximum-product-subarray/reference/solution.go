package exercise

func maxProduct(nums []int) int {
	smallest := nums[0]
	largest := nums[0]
	best := nums[0]
	for index := 1; index < len(nums); index++ {
		value := nums[index]
		withSmallest := smallest * value
		withLargest := largest * value
		smallest = min(value, min(withSmallest, withLargest))
		largest = max(value, max(withSmallest, withLargest))
		best = max(best, largest)
	}
	return best
}
