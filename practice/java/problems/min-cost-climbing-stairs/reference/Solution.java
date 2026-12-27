class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int twoBack = 0;
        int oneBack = 0;
        for (int price : cost) {
            int current = price + Math.min(oneBack, twoBack);
            twoBack = oneBack;
            oneBack = current;
        }
        return Math.min(oneBack, twoBack);
    }
}
