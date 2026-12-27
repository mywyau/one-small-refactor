package exercise

func spiralOrder(matrix [][]int) []int {
	result := []int{}
	if len(matrix) == 0 {
		return result
	}
	var top int = 0
	bottom := len(matrix) - 1
	var left int = 0
	right := len(matrix[0]) - 1
	for left <= right && top <= bottom {
		for column := left; column < right+1; column++ {
			result = append(result, matrix[top][column])
		}
		top += 1
		for row := top; row < bottom+1; row++ {
			result = append(result, matrix[row][right])
		}
		right -= 1
		if top <= bottom {
			for column := right; column > left-1; column-- {
				result = append(result, matrix[bottom][column])
			}
			bottom -= 1
		}
		if left <= right {
			for row := bottom; row > top-1; row-- {
				result = append(result, matrix[row][left])
			}
			left += 1
		}
	}
	return result
}
