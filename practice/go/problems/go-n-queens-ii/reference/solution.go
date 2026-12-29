package exercise

func totalNQueens(n int) int {
	return countPlacements(1<<n-1, 0, 0, 0)
}

func countPlacements(full int, used int, down int, up int) int {
	if used == full {
		return 1
	}
	available := full & ^(used | down | up)
	var result int = 0
	for available != 0 {
		chosen := available & -available
		available ^= chosen
		result += countPlacements(full, used|chosen, (down|chosen)<<1, (up|chosen)>>1)
	}
	return result
}
