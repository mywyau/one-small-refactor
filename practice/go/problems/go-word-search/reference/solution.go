package exercise

func exist(board [][]byte, word string) bool {
	if len(word) == 0 {
		return true
	}
	if len(board) == 0 || len(board[0]) == 0 {
		return false
	}
	visited := make([][]bool, len(board))
	for row := range visited {
		visited[row] = make([]bool, len(board[0]))
	}
	for row := 0; row < len(board); row++ {
		for column := 0; column < len(board[0]); column++ {
			if search(board, visited, word, row, column, 0) {
				return true
			}
		}
	}
	return false
}

func search(board [][]byte, visited [][]bool, word string, row int, column int, index int) bool {
	if row < 0 || row >= len(board) || column < 0 || column >= len(board[0]) {
		return false
	}
	if visited[row][column] || board[row][column] != word[index] {
		return false
	}
	if index+1 == len(word) {
		return true
	}
	visited[row][column] = true
	found := search(board, visited, word, row+1, column, index+1) || search(board, visited, word, row-1, column, index+1) || search(board, visited, word, row, column+1, index+1) || search(board, visited, word, row, column-1, index+1)
	visited[row][column] = false
	return found
}
