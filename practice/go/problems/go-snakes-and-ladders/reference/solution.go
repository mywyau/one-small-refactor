package exercise

func snakesAndLadders(board [][]int) int {
	size := len(board)
	finish := size * size
	queue := make([]int, finish)
	distance := make([]int, finish+1)
	distance[1] = 1
	queue[0] = 1
	var read int = 0
	var end int = 1
	for read < end {
		square := queue[read]
		read += 1
		if square == finish {
			return distance[square] - 1
		}
		for landing := square + 1; landing < min(square+6, finish)+1; landing++ {
			offset := (landing - 1) / size
			column := (landing - 1) % size
			if offset%2 == 1 {
				column = size - 1 - column
			}
			destination := board[size-1-offset][column]
			if destination == -1 {
				destination = landing
			}
			if distance[destination] == 0 {
				distance[destination] = distance[square] + 1
				queue[end] = destination
				end += 1
			}
		}
	}
	return -1
}
