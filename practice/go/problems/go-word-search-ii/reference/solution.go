package exercise

func findWords(board [][]byte, words []string) []string {
	if len(board) == 0 || len(board[0]) == 0 {
		return []string{}
	}
	var capacity int = 1
	for _, word := range words {
		capacity += len(word)
	}
	children := make([][]int, capacity)
	for row := range children {
		children[row] = make([]int, 26)
	}
	wordIndex := make([]int, capacity)
	var nextNode int = 1
	for index := 0; index < len(words); index++ {
		var current int = 0
		word := words[index]
		for position := 0; position < len(word); position++ {
			letter := int(word[position]) - int('a')
			if children[current][letter] == 0 {
				children[current][letter] = nextNode
				nextNode += 1
			}
			current = children[current][letter]
		}
		wordIndex[current] = index + 1
	}
	result := make([]string, len(words))
	count := make([]int, 1)
	directions := []int{1, 0, -1, 0, 1}
	for row := 0; row < len(board); row++ {
		for column := 0; column < len(board[0]); column++ {
			search(board, words, children, wordIndex, directions, result, count, row, column, 0)
		}
	}
	return result[:count[0]]
}

func search(board [][]byte, words []string, children [][]int, wordIndex []int, directions []int, result []string, count []int, row int, column int, parent int) {
	letter := board[row][column]
	if letter == '#' {
		return
	}
	nextNode := children[parent][int(letter)-int('a')]
	if nextNode == 0 {
		return
	}
	if wordIndex[nextNode] > 0 {
		result[count[0]] = words[wordIndex[nextNode]-1]
		count[0] += 1
		wordIndex[nextNode] = 0
	}
	board[row][column] = '#'
	for direction := 0; direction < 4; direction++ {
		r := row + directions[direction]
		c := column + directions[direction+1]
		if r >= 0 && r < len(board) && c >= 0 && c < len(board[0]) {
			search(board, words, children, wordIndex, directions, result, count, r, c, nextNode)
		}
	}
	board[row][column] = letter
}
