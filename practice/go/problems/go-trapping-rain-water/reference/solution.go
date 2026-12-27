package exercise

func trap(height []int) int {
	var left int = 0
	right := len(height) - 1
	var leftMax int = 0
	var rightMax int = 0
	var water int = 0
	for left <= right {
		if leftMax <= rightMax {
			leftMax = max(leftMax, height[left])
			water += leftMax - height[left]
			left += 1
		} else {
			rightMax = max(rightMax, height[right])
			water += rightMax - height[right]
			right -= 1
		}
	}
	return water
}
