package exercise

func maxProfit(k int, prices []int) int {
	if k == 0 || len(prices) < 2 {
		return 0
	}
	if k >= len(prices)/2 {
		var profit int = 0
		for day := 1; day < len(prices); day++ {
			profit += max(0, prices[day]-prices[day-1])
		}
		return profit
	}
	buy := make([]int, k+1)
	sell := make([]int, k+1)
	for transaction := 1; transaction < k+1; transaction++ {
		buy[transaction] = -prices[0]
	}
	for _, price := range prices {
		for transaction := 1; transaction < k+1; transaction++ {
			buy[transaction] = max(buy[transaction], sell[transaction-1]-price)
			sell[transaction] = max(sell[transaction], buy[transaction]+price)
		}
	}
	return sell[k]
}
