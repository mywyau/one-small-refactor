package exercise

func largestRectangleArea(heights []int) int {
	stack := make([]int, len(heights))
	var size int = 0
	var best int = 0
	for right := 0; right < len(heights)+1; right++ {
		var current int = 0
		if right < len(heights) {
			current = heights[right]
		}
		for size > 0 && heights[stack[size-1]] > current {
			size -= 1
			height := heights[stack[size]]
			left := -1
			if size > 0 {
				left = stack[size-1]
			}
			best = max(best, height*(right-left-1))
		}
		if right < len(heights) {
			stack[size] = right
			size += 1
		}
	}
	return best
}
