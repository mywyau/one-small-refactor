package exercise

func canPartition(nums []int) bool {
	var total int = 0
	for _, value := range nums {
		total += value
	}
	if total%2 != 0 {
		return false
	}
	target := total / 2
	reachable := make([]bool, target+1)
	reachable[0] = true
	for _, value := range nums {
		for sumValue := target; sumValue > value-1; sumValue-- {
			reachable[sumValue] = reachable[sumValue] || reachable[sumValue-value]
		}
	}
	return reachable[target]
}
