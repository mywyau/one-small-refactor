class Solution {
    public int maxProfit(int[] prices) {
        if (prices.length == 0) {
            return 0;
        }
        int holding = -prices[0];
        int sold = 0;
        int resting = 0;
        for (int day = 1; day < prices.length; day++) {
            int buyOrHold = Math.max(holding, resting - prices[day]);
            int nextRest = Math.max(resting, sold);
            sold = holding + prices[day];
            holding = buyOrHold;
            resting = nextRest;
        }
        return Math.max(sold, resting);
    }
}
