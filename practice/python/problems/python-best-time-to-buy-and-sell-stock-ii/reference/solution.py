class Solution:
    def max_profit(self, prices: list[int]) -> int:
        profit = 0
        for day in range(1, len(prices)):
            profit += max(0, prices[day] - prices[day - 1])
        return profit
