package exercise

func canJump(nums []int) bool {
	var furthest int = 0
	for index := 0; index < len(nums); index++ {
		if index > furthest {
			return false
		}
		furthest = max(furthest, index+nums[index])
	}
	return true
}
