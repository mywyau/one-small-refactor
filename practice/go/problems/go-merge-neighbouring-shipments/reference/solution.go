package exercise

func minimumMergeCost(weights []int) int {
	count := len(weights)
	if count < 2 {
		return 0
	}
	prefixSums := make([]int, count+1)
	for index := 0; index < count; index++ {
		prefixSums[index+1] = prefixSums[index] + weights[index]
	}
	costs := make([][]int, count)
	for row := range costs {
		costs[row] = make([]int, count)
	}
	for length := 2; length < count+1; length++ {
		for left := 0; left < count-length+1; left++ {
			right := left + length - 1
			weight := prefixSums[right+1] - prefixSums[left]
			var best int = 2147483647
			for split := left; split < right; split++ {
				best = min(best, costs[left][split]+costs[split+1][right]+weight)
			}
			costs[left][right] = best
		}
	}
	return costs[0][count-1]
}
