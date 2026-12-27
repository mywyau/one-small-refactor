package exercise

func jump(nums []int) int {
	var jumps int = 0
	var boundary int = 0
	var furthest int = 0
	for index := 0; index < len(nums)-1; index++ {
		furthest = max(furthest, index+nums[index])
		if index == boundary {
			jumps += 1
			boundary = furthest
		}
	}
	return jumps
}
