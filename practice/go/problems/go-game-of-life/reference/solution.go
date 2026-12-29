package exercise

func gameOfLife(board [][]int) {
	for row := 0; row < len(board); row++ {
		for col := 0; col < len(board[row]); col++ {
			var neighbours int = 0
			for dr := -1; dr < 2; dr++ {
				for dc := -1; dc < 2; dc++ {
					r := row + dr
					c := col + dc
					if (dr != 0 || dc != 0) && r >= 0 && r < len(board) && c >= 0 && c < len(board[r]) {
						neighbours += board[r][c] & 1
					}
				}
			}
			if neighbours == 3 || neighbours == 2 && board[row][col] == 1 {
				board[row][col] |= 2
			}
		}
	}
	for _, row := range board {
		for col := 0; col < len(row); col++ {
			row[col] >>= 1
		}
	}
}
