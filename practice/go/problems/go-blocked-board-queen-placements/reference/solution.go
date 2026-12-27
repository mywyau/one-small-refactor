package exercise

func countArrangements(size int, blocked [][]int) int {
	blockedColumns := make([]int, size)
	for _, square := range blocked {
		blockedColumns[square[0]] |= 1 << square[1]
	}
	return place(0, 0, 0, 0, 1<<size-1, blockedColumns)
}

func place(row int, used int, descending int, ascending int, full int, blocked []int) int {
	if row == len(blocked) {
		return 1
	}
	choices := full & ^(used | descending | ascending | blocked[row])
	var total int = 0
	for choices != 0 {
		column := choices & -choices
		choices ^= column
		total += place(row+1, used|column, (descending|column)<<1, (ascending|column)>>1, full, blocked)
	}
	return total
}
