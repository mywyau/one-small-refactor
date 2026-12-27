package exercise

func wallsAndGates(rooms [][]int) {
	if len(rooms) == 0 || len(rooms[0]) == 0 {
		return
	}
	rows := len(rooms)
	columns := len(rooms[0])
	queue := make([]int, rows*columns)
	var read int = 0
	var next int = 0
	for row := 0; row < rows; row++ {
		for column := 0; column < columns; column++ {
			if rooms[row][column] == 0 {
				queue[next] = row*columns + column
				next += 1
			}
		}
	}
	directions := []int{1, 0, -1, 0, 1}
	for read < next {
		row := queue[read] / columns
		column := queue[read] % columns
		read += 1
		for direction := 0; direction < 4; direction++ {
			r := row + directions[direction]
			c := column + directions[direction+1]
			if r >= 0 && r < rows && c >= 0 && c < columns && rooms[r][c] == 2147483647 {
				rooms[r][c] = rooms[row][column] + 1
				queue[next] = r*columns + c
				next += 1
			}
		}
	}
}
