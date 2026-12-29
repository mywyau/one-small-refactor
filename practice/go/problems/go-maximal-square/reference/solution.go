package exercise

func maximalSquare(matrix [][]byte) int {
	var best int = 0
	sizes := make([]int, len(matrix[0])+1)
	for _, row := range matrix {
		var diagonal int = 0
		for col := 1; col < len(sizes); col++ {
			above := sizes[col]
			if row[col-1] == '1' {
				sizes[col] = 1 + min(diagonal, min(above, sizes[col-1]))
			} else {
				sizes[col] = 0
			}
			best = max(best, sizes[col])
			diagonal = above
		}
	}
	return best * best
}
