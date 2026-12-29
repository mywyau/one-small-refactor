package exercise

func construct(grid [][]int) *QuadNode {
	size := len(grid)
	sums := make([][]int, size+1)
	for row := range sums {
		sums[row] = make([]int, size+1)
	}
	for row := 0; row < size; row++ {
		for col := 0; col < size; col++ {
			sums[row+1][col+1] = grid[row][col] + sums[row][col+1] + sums[row+1][col] - sums[row][col]
		}
	}
	return build(sums, 0, 0, size)
}

func build(sums [][]int, row int, col int, size int) *QuadNode {
	bottom := row + size
	right := col + size
	count := sums[bottom][right] - sums[row][right] - sums[bottom][col] + sums[row][col]
	if count == 0 || count == size*size {
		return &QuadNode{Val: count > 0, IsLeaf: true}
	}
	half := size / 2
	topLeft := build(sums, row, col, half)
	topRight := build(sums, row, col+half, half)
	bottomLeft := build(sums, row+half, col, half)
	bottomRight := build(sums, row+half, col+half, half)
	return &QuadNode{Val: false, IsLeaf: false, TopLeft: topLeft, TopRight: topRight, BottomLeft: bottomLeft, BottomRight: bottomRight}
}
