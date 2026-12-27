package exercise

func missingNumber(nums []int) int {
	missing := len(nums)
	for index := 0; index < len(nums); index++ {
		missing ^= index ^ nums[index]
	}
	return missing
}
