package exercise

func setZeroes(matrix [][]int) {
	if len(matrix) == 0 || len(matrix[0]) == 0 {
		return
	}
	var firstColumn bool = false
	var firstRow bool = false
	for _, row := range matrix {
		firstColumn = firstColumn || row[0] == 0
	}
	for _, value := range matrix[0] {
		firstRow = firstRow || value == 0
	}
	for row := 1; row < len(matrix); row++ {
		for column := 1; column < len(matrix[0]); column++ {
			if matrix[row][column] == 0 {
				matrix[row][0] = 0
				matrix[0][column] = 0
			}
		}
	}
	for row := 1; row < len(matrix); row++ {
		for column := 1; column < len(matrix[0]); column++ {
			if matrix[row][0] == 0 || matrix[0][column] == 0 {
				matrix[row][column] = 0
			}
		}
	}
	if firstColumn {
		for _, row := range matrix {
			row[0] = 0
		}
	}
	if firstRow {
		for column := 0; column < len(matrix[0]); column++ {
			matrix[0][column] = 0
		}
	}
}
