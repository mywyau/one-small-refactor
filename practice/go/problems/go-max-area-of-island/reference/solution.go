package exercise

func maxAreaOfIsland(grid [][]int) int {
	if len(grid) == 0 || len(grid[0]) == 0 {
		return 0
	}
	visited := make([][]bool, len(grid))
	for row := range visited {
		visited[row] = make([]bool, len(grid[0]))
	}
	rows := make([]int, len(grid)*len(grid[0]))
	columns := make([]int, len(rows))
	directions := []int{1, 0, -1, 0, 1}
	var largest int = 0
	for row := 0; row < len(grid); row++ {
		for column := 0; column < len(grid[0]); column++ {
			if grid[row][column] == 1 && !visited[row][column] {
				largest = max(largest, area(grid, visited, rows, columns, directions, row, column))
			}
		}
	}
	return largest
}

func area(grid [][]int, visited [][]bool, rows []int, columns []int, directions []int, startRow int, startColumn int) int {
	visited[startRow][startColumn] = true
	rows[0] = startRow
	columns[0] = startColumn
	var read int = 0
	var count int = 1
	for read < count {
		row := rows[read]
		column := columns[read]
		read += 1
		for direction := 0; direction < 4; direction++ {
			nextRow := row + directions[direction]
			nextColumn := column + directions[direction+1]
			if nextRow >= 0 && nextRow < len(grid) && nextColumn >= 0 && nextColumn < len(grid[0]) {
				if grid[nextRow][nextColumn] == 1 && !visited[nextRow][nextColumn] {
					visited[nextRow][nextColumn] = true
					rows[count] = nextRow
					columns[count] = nextColumn
					count += 1
				}
			}
		}
	}
	return count
}
