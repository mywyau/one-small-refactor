package exercise

func rotate(matrix [][]int) {
	size := len(matrix)
	for row := 0; row < size; row++ {
		for column := row + 1; column < size; column++ {
			saved := matrix[row][column]
			matrix[row][column] = matrix[column][row]
			matrix[column][row] = saved
		}
	}
	for _, row := range matrix {
		for left := 0; left < size/2; left++ {
			right := size - 1 - left
			saved := row[left]
			row[left] = row[right]
			row[right] = saved
		}
	}
}
