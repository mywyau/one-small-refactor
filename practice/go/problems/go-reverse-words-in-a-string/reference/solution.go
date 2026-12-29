package exercise

import "strings"

func reverseWords(s string) string {
	wordsFound := strings.Fields(strings.TrimSpace(s))
	reversedWords := []string{}
	for index := len(wordsFound) - 1; index > -1; index-- {
		reversedWords = append(reversedWords, wordsFound[index])
	}
	return strings.Join(reversedWords, " ")
}
