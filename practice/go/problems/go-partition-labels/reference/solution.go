package exercise

func partitionLabels(s string) []int {
	last := make([]int, 26)
	for index := 0; index < len(s); index++ {
		last[int(s[index])-int('a')] = index
	}
	result := []int{}
	var start int = 0
	var end int = 0
	for index := 0; index < len(s); index++ {
		end = max(end, last[int(s[index])-int('a')])
		if end == index {
			result = append(result, end-start+1)
			start = end + 1
		}
	}
	return result
}
