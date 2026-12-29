package exercise

func removeElement(nums []int, target int) int {
	var written int = 0
	for _, value := range nums {
		if value != target {
			nums[written] = value
			written += 1
		}
	}
	return written
}
