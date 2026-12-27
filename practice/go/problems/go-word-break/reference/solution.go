package exercise

func wordBreak(s string, wordDict []string) bool {
	reachable := make([]bool, len(s)+1)
	reachable[0] = true
	for start := 0; start < len(s); start++ {
		if reachable[start] {
			for _, word := range wordDict {
				end := start + len(word)
				if end <= len(s) && s[start:end] == word {
					reachable[end] = true
				}
			}
		}
	}
	return reachable[len(s)]
}
