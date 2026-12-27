package exercise

func completeRows(blocks int) int {
	rows := 0
	nextRow := 1
	for blocks >= nextRow {
		blocks -= nextRow
		rows++
		nextRow++
	}
	return rows
}
