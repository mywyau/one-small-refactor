package exercise

func isValidSudoku(board [][]byte) bool {
	var rows, columns, boxes [9]uint16
	for row, cells := range board {
		for column, digit := range cells {
			if digit == '.' {
				continue
			}
			bit := uint16(1) << (digit - '1')
			box := (row/3)*3 + column/3
			if (rows[row]|columns[column]|boxes[box])&bit != 0 {
				return false
			}
			rows[row] |= bit
			columns[column] |= bit
			boxes[box] |= bit
		}
	}
	return true
}
