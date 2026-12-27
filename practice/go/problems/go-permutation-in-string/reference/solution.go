package exercise

func checkInclusion(s1 string, s2 string) bool {
	width := len(s1)
	if width > len(s2) {
		return false
	}
	if width == 0 {
		return true
	}
	difference := make([]int, 26)
	for i := 0; i < width; i++ {
		index := int(s1[i]) - int('a')
		difference[index] += 1
	}
	for right := 0; right < len(s2); right++ {
		incoming := int(s2[right]) - int('a')
		difference[incoming] -= 1
		if right >= width {
			outgoing := int(s2[right-width]) - int('a')
			difference[outgoing] += 1
		}
		if right+1 >= width && allZero(difference) {
			return true
		}
	}
	return false
}

func allZero(counts []int) bool {
	for _, count := range counts {
		if count != 0 {
			return false
		}
	}
	return true
}
