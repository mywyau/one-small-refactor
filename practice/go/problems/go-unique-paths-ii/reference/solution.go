package exercise

func uniquePathsWithObstacles(obstacleGrid [][]int) int {
	paths := make([]int, len(obstacleGrid[0]))
	paths[0] = 1
	for _, row := range obstacleGrid {
		for col := 0; col < len(row); col++ {
			if row[col] == 1 {
				paths[col] = 0
			} else if col > 0 {
				paths[col] += paths[col-1]
			}
		}
	}
	return paths[len(paths)-1]
}
