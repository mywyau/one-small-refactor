class Solution {
    public int minPathSum(int[][] grid) {
        int[] costs = new int[grid[0].length];
        costs[0] = grid[0][0];
        for (int col = 1; col < costs.length; col++) {
            costs[col] = costs[col - 1] + grid[0][col];
        }
        for (int row = 1; row < grid.length; row++) {
            costs[0] += grid[row][0];
            for (int col = 1; col < costs.length; col++) {
                costs[col] = grid[row][col] + Math.min(costs[col], costs[col - 1]);
            }
        }
        return costs[costs.length - 1];
    }
}
