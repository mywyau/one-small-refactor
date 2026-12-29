package exercise

func minimumTotal(triangle [][]int) int {
	rows := len(triangle)
	costs := make([]int, rows)
	for col := 0; col < rows; col++ {
		costs[col] = triangle[rows-1][col]
	}
	for row := rows - 2; row > -1; row-- {
		for col := 0; col < row+1; col++ {
			costs[col] = triangle[row][col] + min(costs[col], costs[col+1])
		}
	}
	return costs[0]
}
