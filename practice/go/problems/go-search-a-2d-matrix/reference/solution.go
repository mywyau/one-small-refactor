package exercise

func searchMatrix(matrix [][]int, target int) bool {
	if len(matrix) == 0 || len(matrix[0]) == 0 {
		return false
	}
	columns := len(matrix[0])
	var low int = 0
	high := len(matrix)*columns - 1
	for low <= high {
		mid := low + (high-low)/2
		value := matrix[mid/columns][mid%columns]
		if value == target {
			return true
		}
		if value < target {
			low = mid + 1
		} else {
			high = mid - 1
		}
	}
	return false
}
