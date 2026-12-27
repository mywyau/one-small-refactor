package exercise

func findTargetSumWays(nums []int, target int) int {
	var total int = 0
	for _, value := range nums {
		total += value
	}
	if target < -total || target > total || (total+target)%2 != 0 {
		return 0
	}
	positiveSum := (total + target) / 2
	ways := make([]int, positiveSum+1)
	ways[0] = 1
	for _, value := range nums {
		for subtotal := positiveSum; subtotal > value-1; subtotal-- {
			ways[subtotal] += ways[subtotal-value]
		}
	}
	return ways[positiveSum]
}
