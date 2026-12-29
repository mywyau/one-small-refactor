class Solution:
    def max_profit(self, prices: list[int]) -> int:
        firstBuy = -prices[0]
        firstSell = 0
        secondBuy = firstBuy
        secondSell = 0
        for price in prices:
            firstBuy = max(firstBuy, -price)
            firstSell = max(firstSell, firstBuy + price)
            secondBuy = max(secondBuy, firstSell - price)
            secondSell = max(secondSell, secondBuy + price)
        return secondSell
