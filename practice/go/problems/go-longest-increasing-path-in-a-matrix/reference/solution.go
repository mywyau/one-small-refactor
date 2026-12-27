package exercise

func longestIncreasingPath(matrix [][]int) int {
	if len(matrix) == 0 || len(matrix[0]) == 0 {
		return 0
	}
	lengths := make([][]int, len(matrix))
	for row := range lengths {
		lengths[row] = make([]int, len(matrix[0]))
	}
	var best int = 0
	directions := []int{1, 0, -1, 0, 1}
	for row := 0; row < len(matrix); row++ {
		for column := 0; column < len(matrix[0]); column++ {
			best = max(best, visit(matrix, lengths, directions, row, column))
		}
	}
	return best
}

func visit(matrix [][]int, lengths [][]int, directions []int, row int, column int) int {
	if lengths[row][column] > 0 {
		return lengths[row][column]
	}
	var best int = 1
	for direction := 0; direction < 4; direction++ {
		r := row + directions[direction]
		c := column + directions[direction+1]
		if r >= 0 && r < len(matrix) && c >= 0 && c < len(matrix[0]) && matrix[r][c] > matrix[row][column] {
			best = max(best, 1+visit(matrix, lengths, directions, r, c))
		}
	}
	lengths[row][column] = best
	return best
}
