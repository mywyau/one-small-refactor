package exercise

import "slices"

func partition(s string) [][]string {
	return search(s, 0, []string{}, [][]string{})
}

func search(s string, start int, pathInput []string, resultInput [][]string) [][]string {
	path := pathInput
	result := resultInput
	if start == len(s) {
		result = append(result, slices.Clone(path))
		return result
	}
	for end := start; end < len(s); end++ {
		if palindrome(s, start, end) {
			path = append(path, s[start:end+1])
			result = search(s, end+1, path, result)
			path = path[:len(path)-1]
		}
	}
	return result
}

func palindrome(s string, start int, end int) bool {
	left := start
	right := end
	for left < right {
		if s[left] != s[right] {
			return false
		}
		left += 1
		right -= 1
	}
	return true
}
