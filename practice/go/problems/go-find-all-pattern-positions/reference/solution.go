package exercise

func patternPositions(text string, pattern string) []int {
	if len(pattern) == 0 {
		return []int{}
	}
	fallback := make([]int, len(pattern))
	var matched int = 0
	for index := 1; index < len(pattern); index++ {
		for matched > 0 && pattern[matched] != pattern[index] {
			matched = fallback[matched-1]
		}
		if pattern[matched] == pattern[index] {
			matched += 1
		}
		fallback[index] = matched
	}
	matched = 0
	positions := []int{}
	for index := 0; index < len(text); index++ {
		for matched > 0 && pattern[matched] != text[index] {
			matched = fallback[matched-1]
		}
		if pattern[matched] == text[index] {
			matched += 1
		}
		if matched == len(pattern) {
			positions = append(positions, index-len(pattern)+1)
			matched = fallback[matched-1]
		}
	}
	return positions
}
