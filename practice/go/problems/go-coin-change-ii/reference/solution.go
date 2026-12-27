package exercise

func change(amount int, coins []int) int {
	combinations := make([]int, amount+1)
	combinations[0] = 1
	for _, coin := range coins {
		for subtotal := coin; subtotal < amount+1; subtotal++ {
			combinations[subtotal] += combinations[subtotal-coin]
		}
	}
	return combinations[amount]
}
