package exercise

func lengthOfLastWord(s string) int {
	index := len(s) - 1
	for index >= 0 && (s[index] == ' ') {
		index -= 1
	}
	end := index
	for index >= 0 && !(s[index] == ' ') {
		index -= 1
	}
	return end - index
}
