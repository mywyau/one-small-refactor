package exercise

func maxArea(height []int) int {
	var left int = 0
	right := len(height) - 1
	var best int = 0
	for left < right {
		area := (right - left) * min(height[left], height[right])
		best = max(best, area)
		if height[left] <= height[right] {
			left += 1
		} else {
			right -= 1
		}
	}
	return best
}
