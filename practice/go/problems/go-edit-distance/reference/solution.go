package exercise

func minDistance(word1 string, word2 string) int {
	costs := make([]int, len(word2)+1)
	for j := 0; j < len(costs); j++ {
		costs[j] = j
	}
	for i := 1; i < len(word1)+1; i++ {
		diagonal := costs[0]
		costs[0] = i
		for j := 1; j < len(word2)+1; j++ {
			above := costs[j]
			if word1[i-1] == word2[j-1] {
				costs[j] = diagonal
			} else {
				costs[j] = 1 + min(diagonal, min(above, costs[j-1]))
			}
			diagonal = above
		}
	}
	return costs[len(word2)]
}
