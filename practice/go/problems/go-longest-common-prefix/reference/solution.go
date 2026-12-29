package exercise

func longestCommonPrefix(strs []string) string {
	shortest := len(strs[0])
	for _, word := range strs {
		limit := min(shortest, len(word))
		var shared int = 0
		for shared < limit && strs[0][shared] == word[shared] {
			shared += 1
		}
		shortest = shared
	}
	return strs[0][0:shortest]
}
