package exercise

func hIndex(citations []int) int {
	papers := len(citations)
	counts := make([]int, papers+1)
	for _, value := range citations {
		counts[min(value, papers)] += 1
	}
	var atLeast int = 0
	for h := papers; h > -1; h-- {
		atLeast += counts[h]
		if atLeast >= h {
			return h
		}
	}
	return 0
}
