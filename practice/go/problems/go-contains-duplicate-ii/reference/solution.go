package exercise

func containsNearbyDuplicate(nums []int, k int) bool {
	positions := make(map[int]int)
	for index := 0; index < len(nums); index++ {
		previous := positions[nums[index]]
		if previous > 0 && index+1-previous <= k {
			return true
		}
		positions[nums[index]] = index + 1
	}
	return false
}
