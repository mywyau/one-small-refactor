package exercise

func minPathSum(grid [][]int) int {
	costs := make([]int, len(grid[0]))
	costs[0] = grid[0][0]
	for col := 1; col < len(costs); col++ {
		costs[col] = costs[col-1] + grid[0][col]
	}
	for row := 1; row < len(grid); row++ {
		costs[0] += grid[row][0]
		for col := 1; col < len(costs); col++ {
			costs[col] = grid[row][col] + min(costs[col], costs[col-1])
		}
	}
	return costs[len(costs)-1]
}
