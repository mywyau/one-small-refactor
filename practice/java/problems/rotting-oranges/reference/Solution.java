class Solution {
    public int orangesRotting(int[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int rows = grid.length;
        int columns = grid[0].length;
        int[] queue = new int[rows * columns];
        int[] distances = new int[queue.length];
        int read = 0;
        int next = 0;
        int fresh = 0;
        int minutes = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 1) {
                    fresh += 1;
                } else if (grid[row][column] == 2) {
                    queue[next] = row * columns + column;
                    next += 1;
                }
            }
        }
        int[] directions = new int[]{1, 0, -1, 0, 1};
        while (read < next) {
            int row = queue[read] / columns;
            int column = queue[read] % columns;
            int distance = distances[read];
            read += 1;
            for (int direction = 0; direction < 4; direction++) {
                int r = row + directions[direction];
                int c = column + directions[direction + 1];
                if (r >= 0 && r < rows && c >= 0 && c < columns && grid[r][c] == 1) {
                    grid[r][c] = 2;
                    fresh -= 1;
                    queue[next] = r * columns + c;
                    distances[next] = distance + 1;
                    minutes = distance + 1;
                    next += 1;
                }
            }
        }
        if (fresh > 0) {
            return -1;
        }
        return minutes;
    }
}
