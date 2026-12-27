package exercise

func countBits(n int) []int {
	counts := make([]int, n+1)
	for value := 1; value < n+1; value++ {
		counts[value] = counts[value/2] + value%2
	}
	return counts
}
