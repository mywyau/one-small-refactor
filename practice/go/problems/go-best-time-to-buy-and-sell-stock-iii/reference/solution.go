package exercise

func maxProfit(prices []int) int {
	firstBuy := -prices[0]
	var firstSell int = 0
	secondBuy := firstBuy
	var secondSell int = 0
	for _, price := range prices {
		firstBuy = max(firstBuy, -price)
		firstSell = max(firstSell, firstBuy+price)
		secondBuy = max(secondBuy, firstSell-price)
		secondSell = max(secondSell, secondBuy+price)
	}
	return secondSell
}
