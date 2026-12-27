package exercise

func countSubstrings(s string) int {
	var count int = 0
	for center := 0; center < len(s); center++ {
		count += expand(s, center, center)
		count += expand(s, center, center+1)
	}
	return count
}

func expand(s string, first int, last int) int {
	left := first
	right := last
	var count int = 0
	for left >= 0 && right < len(s) && s[left] == s[right] {
		count += 1
		left -= 1
		right += 1
	}
	return count
}
