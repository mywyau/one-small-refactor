package exercise

func solve(board [][]byte) {
	if len(board) == 0 || len(board[0]) == 0 {
		return
	}
	rows := len(board)
	columns := len(board[0])
	queue := make([]int, rows*columns)
	var read int = 0
	var next int = 0
	for r := 0; r < rows; r++ {
		for c := 0; c < columns; c++ {
			if (r == 0 || r == rows-1 || c == 0 || c == columns-1) && board[r][c] == 'O' {
				board[r][c] = '#'
				queue[next] = r*columns + c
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
			if r >= 0 && r < rows && c >= 0 && c < columns && board[r][c] == 'O' {
				board[r][c] = '#'
				queue[next] = r*columns + c
				next += 1
			}
		}
	}
	for r := 0; r < rows; r++ {
		for c := 0; c < columns; c++ {
			if board[r][c] == 'O' {
				board[r][c] = 'X'
			} else if board[r][c] == '#' {
				board[r][c] = 'O'
			}
		}
	}
}
