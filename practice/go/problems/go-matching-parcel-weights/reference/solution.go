package exercise

func countMatchingWeights(north []int, south []int, east []int, west []int, target int) int {
	pairCounts := make(map[int]int)
	for _, first := range north {
		for _, second := range south {
			weight := first + second
			pairCounts[weight] = pairCounts[weight] + 1
		}
	}
	var result int = 0
	for _, first := range east {
		for _, second := range west {
			needed := target - first - second
			result += pairCounts[needed]
		}
	}
	return result
}
