package exercise

func characterReplacement(s string, k int) int {
	counts := make([]int, 26)
	var left int = 0
	var mostFrequent int = 0
	var best int = 0
	for right := 0; right < len(s); right++ {
		incoming := int(s[right]) - int('A')
		counts[incoming] += 1
		mostFrequent = max(mostFrequent, counts[incoming])
		for right-left+1-mostFrequent > k {
			outgoing := int(s[left]) - int('A')
			counts[outgoing] -= 1
			left += 1
		}
		best = max(best, right-left+1)
	}
	return best
}
