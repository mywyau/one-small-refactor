package exercise

func swimInWater(grid [][]int) int {
	last := len(grid) - 1
	low := max(grid[0][0], grid[last][last])
	high := low
	for _, row := range grid {
		for _, height := range row {
			high = max(high, height)
		}
	}
	for low < high {
		level := low + (high-low)/2
		if canReach(grid, level) {
			high = level
		} else {
			low = level + 1
		}
	}
	return low
}

func canReach(grid [][]int, level int) bool {
	size := len(grid)
	visited := make([][]bool, size)
	for row := range visited {
		visited[row] = make([]bool, size)
	}
	visited[0][0] = true
	queue := make([]int, size*size)
	directions := []int{1, 0, -1, 0, 1}
	var read int = 0
	var next int = 1
	for read < next {
		row := queue[read] / size
		column := queue[read] % size
		read += 1
		if row == size-1 && column == size-1 {
			return true
		}
		for direction := 0; direction < 4; direction++ {
			r := row + directions[direction]
			c := column + directions[direction+1]
			if r >= 0 && r < size && c >= 0 && c < size && !visited[r][c] && grid[r][c] <= level {
				visited[r][c] = true
				queue[next] = r*size + c
				next += 1
			}
		}
	}
	return false
}
