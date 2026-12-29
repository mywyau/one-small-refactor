package exercise

func trailingZeroes(n int) int {
	remaining := n
	var zeros int = 0
	for remaining >= 5 {
		remaining = remaining / 5
		zeros += remaining
	}
	return zeros
}
