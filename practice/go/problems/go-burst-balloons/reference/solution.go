package exercise

func maxCoins(nums []int) int {
	balloons := make([]int, len(nums)+2)
	balloons[0] = 1
	balloons[len(balloons)-1] = 1
	for i := 0; i < len(nums); i++ {
		balloons[i+1] = nums[i]
	}
	best := make([][]int, len(balloons))
	for row := range best {
		best[row] = make([]int, len(balloons))
	}
	for gap := 2; gap < len(balloons); gap++ {
		for left := 0; left < len(balloons)-gap; left++ {
			right := left + gap
			for last := left + 1; last < right; last++ {
				coins := balloons[left] * balloons[last] * balloons[right]
				total := best[left][last] + coins + best[last][right]
				best[left][right] = max(best[left][right], total)
			}
		}
	}
	return best[0][len(balloons)-1]
}
