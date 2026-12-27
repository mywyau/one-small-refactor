package exercise

func orangesRotting(grid [][]int) int {
	if len(grid) == 0 || len(grid[0]) == 0 {
		return 0
	}
	rows := len(grid)
	columns := len(grid[0])
	queue := make([]int, rows*columns)
	distances := make([]int, len(queue))
	var read int = 0
	var next int = 0
	var fresh int = 0
	var minutes int = 0
	for row := 0; row < rows; row++ {
		for column := 0; column < columns; column++ {
			if grid[row][column] == 1 {
				fresh += 1
			} else if grid[row][column] == 2 {
				queue[next] = row*columns + column
				next += 1
			}
		}
	}
	directions := []int{1, 0, -1, 0, 1}
	for read < next {
		row := queue[read] / columns
		column := queue[read] % columns
		distance := distances[read]
		read += 1
		for direction := 0; direction < 4; direction++ {
			r := row + directions[direction]
			c := column + directions[direction+1]
			if r >= 0 && r < rows && c >= 0 && c < columns && grid[r][c] == 1 {
				grid[r][c] = 2
				fresh -= 1
				queue[next] = r*columns + c
				distances[next] = distance + 1
				minutes = distance + 1
				next += 1
			}
		}
	}
	if fresh > 0 {
		return -1
	}
	return minutes
}
