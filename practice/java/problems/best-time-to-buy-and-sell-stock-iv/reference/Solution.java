class Solution {
    public int maxProfit(int k, int[] prices) {
        if (k == 0 || prices.length < 2) {
            return 0;
        }
        if (k >= prices.length / 2) {
            int profit = 0;
            for (int day = 1; day < prices.length; day++) {
                profit += Math.max(0, prices[day] - prices[day - 1]);
            }
            return profit;
        }
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        for (int transaction = 1; transaction < k + 1; transaction++) {
            buy[transaction] = -prices[0];
        }
        for (int price : prices) {
            for (int transaction = 1; transaction < k + 1; transaction++) {
                buy[transaction] = Math.max(buy[transaction], sell[transaction - 1] - price);
                sell[transaction] = Math.max(sell[transaction], buy[transaction] + price);
            }
        }
        return sell[k];
    }
}
