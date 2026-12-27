package exercise

func pacificAtlantic(heights [][]int) [][]int {
	result := [][]int{}
	if len(heights) == 0 || len(heights[0]) == 0 {
		return result
	}
	pacific := reachable(heights, false)
	atlantic := reachable(heights, true)
	for row := 0; row < len(heights); row++ {
		for column := 0; column < len(heights[0]); column++ {
			if pacific[row][column] && atlantic[row][column] {
				point := []int{}
				point = append(point, row)
				point = append(point, column)
				result = append(result, point)
			}
		}
	}
	return result
}

func reachable(heights [][]int, fromBottomRight bool) [][]bool {
	rowCount := len(heights)
	columnCount := len(heights[0])
	reached := make([][]bool, rowCount)
	for row := range reached {
		reached[row] = make([]bool, columnCount)
	}
	queue := make([]int, rowCount*columnCount)
	var read int = 0
	var next int = 0
	for row := 0; row < rowCount; row++ {
		var border int = 0
		if fromBottomRight {
			border = columnCount - 1
		}
		queue[next] = row*columnCount + border
		reached[row][border] = true
		next += 1
	}
	for column := 0; column < columnCount; column++ {
		var border int = 0
		if fromBottomRight {
			border = rowCount - 1
		}
		if !reached[border][column] {
			reached[border][column] = true
			queue[next] = border*columnCount + column
			next += 1
		}
	}
	directions := []int{1, 0, -1, 0, 1}
	for read < next {
		row := queue[read] / columnCount
		column := queue[read] % columnCount
		read += 1
		for direction := 0; direction < 4; direction++ {
			r := row + directions[direction]
			c := column + directions[direction+1]
			if r >= 0 && r < rowCount && c >= 0 && c < columnCount {
				if !reached[r][c] && heights[r][c] >= heights[row][column] {
					reached[r][c] = true
					queue[next] = r*columnCount + c
					next += 1
				}
			}
		}
	}
	return reached
}
