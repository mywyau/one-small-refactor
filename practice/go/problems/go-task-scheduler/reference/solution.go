package exercise

func leastInterval(tasks []byte, n int) int {
	counts := make([]int, 26)
	for _, task := range tasks {
		counts[int(task)-int('A')] += 1
	}
	var mostFrequent int = 0
	var tied int = 0
	for _, count := range counts {
		if count > mostFrequent {
			mostFrequent = count
			tied = 1
		} else if count == mostFrequent {
			tied += 1
		}
	}
	if mostFrequent == 0 {
		return 0
	}
	return max(len(tasks), (mostFrequent-1)*(n+1)+tied)
}
