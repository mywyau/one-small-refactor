package exercise

func findSubstring(s string, words []string) []int {
	result := []int{}
	if len(words) == 0 {
		return result
	}
	width := len(words[0])
	required := make(map[string]int)
	for _, word := range words {
		required[word] = required[word] + 1
	}
	for offset := 0; offset < width; offset++ {
		left := offset
		right := offset
		var count int = 0
		seen := make(map[string]int)
		for right+width <= len(s) {
			incoming := s[right : right+width]
			right += width
			if required[incoming] == 0 {
				left = right
				count = 0
				seen = make(map[string]int)
			} else {
				seen[incoming] = seen[incoming] + 1
				count += 1
				for seen[incoming] > required[incoming] {
					outgoing := s[left : left+width]
					seen[outgoing] = seen[outgoing] - 1
					left += width
					count -= 1
				}
				if count == len(words) {
					result = append(result, left)
				}
			}
		}
	}
	return result
}
