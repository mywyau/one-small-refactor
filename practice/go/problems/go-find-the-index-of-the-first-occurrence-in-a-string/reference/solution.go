package exercise

func strStr(haystack string, needle string) int {
	if len(needle) == 0 {
		return 0
	}
	fallback := make([]int, len(needle))
	var matched int = 0
	for index := 1; index < len(needle); index++ {
		for matched > 0 && needle[index] != needle[matched] {
			matched = fallback[matched-1]
		}
		if needle[index] == needle[matched] {
			matched += 1
		}
		fallback[index] = matched
	}
	matched = 0
	for index := 0; index < len(haystack); index++ {
		for matched > 0 && haystack[index] != needle[matched] {
			matched = fallback[matched-1]
		}
		if haystack[index] == needle[matched] {
			matched += 1
			if matched == len(needle) {
				return index - matched + 1
			}
		}
	}
	return -1
}
