package exercise

func countCompatibleProfiles(profiles []int, availableMasks []int) []int {
	counts := make([]int, 1<<16)
	for _, profile := range profiles {
		counts[profile] += 1
	}
	for bit := 0; bit < 16; bit++ {
		flag := 1 << bit
		for mask := 0; mask < len(counts); mask++ {
			if mask&flag != 0 {
				counts[mask] += counts[mask^flag]
			}
		}
	}
	results := make([]int, len(availableMasks))
	for index := 0; index < len(results); index++ {
		results[index] = counts[availableMasks[index]]
	}
	return results
}
