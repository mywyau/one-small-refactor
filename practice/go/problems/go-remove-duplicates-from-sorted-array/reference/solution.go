package exercise

func removeDuplicates(nums []int) int {
	var written int = 0
	for _, value := range nums {
		if written == 0 || value != nums[written-1] {
			nums[written] = value
			written += 1
		}
	}
	return written
}
