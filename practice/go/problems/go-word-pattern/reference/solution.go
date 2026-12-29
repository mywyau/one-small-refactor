package exercise

import "strings"

func wordPattern(pattern string, s string) bool {
	wordsFound := strings.Fields(s)
	if len(pattern) != len(wordsFound) {
		return false
	}
	letters := make([]int, 26)
	positions := make(map[string]int)
	for index := 0; index < len(pattern); index++ {
		letter := int(pattern[index]) - int('a')
		word := wordsFound[index]
		if letters[letter] != positions[word] {
			return false
		}
		letters[letter] = index + 1
		positions[word] = index + 1
	}
	return true
}
