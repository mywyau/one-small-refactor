class Solution:
    def max_profit(self, k: int, prices: list[int]) -> int:
        if k == 0 or len(prices) < 2:
            return 0
        if k >= len(prices) // 2:
            profit = 0
            for day in range(1, len(prices)):
                profit += max(0, prices[day] - prices[day - 1])
            return profit
        buy = [0] * (k + 1)
        sell = [0] * (k + 1)
        for transaction in range(1, k + 1):
            buy[transaction] = -prices[0]
        for price in prices:
            for transaction in range(1, k + 1):
                buy[transaction] = max(buy[transaction], sell[transaction - 1] - price)
                sell[transaction] = max(sell[transaction], buy[transaction] + price)
        return sell[k]
