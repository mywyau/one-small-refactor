class Solution {
    public int swimInWater(int[][] grid) {
        int last = grid.length - 1;
        int low = Math.max(grid[0][0], grid[last][last]);
        int high = low;
        for (int[] row : grid) {
            for (int height : row) {
                high = Math.max(high, height);
            }
        }
        while (low < high) {
            int level = low + (high - low) / 2;
            if (canReach(grid, level)) {
                high = level;
            } else {
                low = level + 1;
            }
        }
        return low;
    }

    private boolean canReach(int[][] grid, int level) {
        int size = grid.length;
        boolean[][] visited = new boolean[size][size];
        visited[0][0] = true;
        int[] queue = new int[size * size];
        int[] directions = new int[]{1, 0, -1, 0, 1};
        int read = 0;
        int next = 1;
        while (read < next) {
            int row = queue[read] / size;
            int column = queue[read] % size;
            read += 1;
            if (row == size - 1 && column == size - 1) {
                return true;
            }
            for (int direction = 0; direction < 4; direction++) {
                int r = row + directions[direction];
                int c = column + directions[direction + 1];
                if (r >= 0 && r < size && c >= 0 && c < size && !visited[r][c] && grid[r][c] <= level) {
                    visited[r][c] = true;
                    queue[next] = r * size + c;
                    next += 1;
                }
            }
        }
        return false;
    }
}
