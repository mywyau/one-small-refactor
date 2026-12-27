package exercise

func solveNQueens(n int) [][]string {
	columns := make([]int, n)
	return place(0, n, columns, 0, 0, 0, [][]string{})
}

func place(row int, size int, columns []int, used int, descending int, ascending int, resultInput [][]string) [][]string {
	result := resultInput
	if row == size {
		board := []string{}
		for _, queen := range columns {
			line := make([]byte, size)
			for column := 0; column < size; column++ {
				line[column] = '.'
			}
			line[queen] = 'Q'
			board = append(board, string(line[0:]))
		}
		result = append(result, board)
		return result
	}
	available := (1<<size - 1) & ^(used | descending | ascending)
	for available != 0 {
		bit := available & -available
		available ^= bit
		var position int = 0
		for 1<<position != bit {
			position += 1
		}
		columns[row] = position
		result = place(row+1, size, columns, used|bit, (descending|bit)<<1, (ascending|bit)>>1, result)
	}
	return result
}
