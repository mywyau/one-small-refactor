package exercise

func countSharedReadings(first, second []int) int {
	firstIndex, secondIndex := 0, 0
	matches := 0
	for firstIndex < len(first) && secondIndex < len(second) {
		if first[firstIndex] < second[secondIndex] {
			firstIndex++
		} else if first[firstIndex] > second[secondIndex] {
			secondIndex++
		} else {
			matches++
			firstIndex++
			secondIndex++
		}
	}
	return matches
}
