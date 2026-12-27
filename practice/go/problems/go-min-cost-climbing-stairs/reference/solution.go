package exercise

func minCostClimbingStairs(cost []int) int {
	var twoBack int = 0
	var oneBack int = 0
	for _, price := range cost {
		current := price + min(oneBack, twoBack)
		twoBack = oneBack
		oneBack = current
	}
	return min(oneBack, twoBack)
}
