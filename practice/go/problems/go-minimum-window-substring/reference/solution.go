package exercise

func minWindow(s string, t string) string {
	if len(t) == 0 || len(s) < len(t) {
		return ""
	}
	required := make([]int, 128)
	for index := 0; index < len(t); index++ {
		required[int(t[index])] += 1
	}
	missing := len(t)
	var left int = 0
	var bestStart int = 0
	bestLength := len(s) + 1
	for right := 0; right < len(s); right++ {
		incoming := int(s[right])
		if required[incoming] > 0 {
			missing -= 1
		}
		required[incoming] -= 1
		for missing == 0 {
			if right-left+1 < bestLength {
				bestStart = left
				bestLength = right - left + 1
			}
			outgoing := int(s[left])
			left += 1
			required[outgoing] += 1
			if required[outgoing] > 0 {
				missing += 1
			}
		}
	}
	if bestLength > len(s) {
		return ""
	}
	return s[bestStart : bestStart+bestLength]
}
