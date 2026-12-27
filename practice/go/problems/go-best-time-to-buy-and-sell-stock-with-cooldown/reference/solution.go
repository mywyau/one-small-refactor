package exercise

func maxProfit(prices []int) int {
	if len(prices) == 0 {
		return 0
	}
	holding := -prices[0]
	var sold int = 0
	var resting int = 0
	for day := 1; day < len(prices); day++ {
		buyOrHold := max(holding, resting-prices[day])
		nextRest := max(resting, sold)
		sold = holding + prices[day]
		holding = buyOrHold
		resting = nextRest
	}
	return max(sold, resting)
}
