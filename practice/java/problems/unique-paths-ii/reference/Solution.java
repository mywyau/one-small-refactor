class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int[] paths = new int[obstacleGrid[0].length];
        paths[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int col = 0; col < row.length; col++) {
                if (row[col] == 1) {
                    paths[col] = 0;
                } else if (col > 0) {
                    paths[col] += paths[col - 1];
                }
            }
        }
        return paths[paths.length - 1];
    }
}
