class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int[] rows = new int[grid.length * grid[0].length];
        int[] columns = new int[rows.length];
        int[] directions = new int[]{1, 0, -1, 0, 1};
        int largest = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (grid[row][column] == 1 && !visited[row][column]) {
                    largest = Math.max(largest, area(grid, visited, rows, columns, directions, row, column));
                }
            }
        }
        return largest;
    }

    private int area(int[][] grid, boolean[][] visited, int[] rows, int[] columns, int[] directions, int startRow, int startColumn) {
        visited[startRow][startColumn] = true;
        rows[0] = startRow;
        columns[0] = startColumn;
        int read = 0;
        int count = 1;
        while (read < count) {
            int row = rows[read];
            int column = columns[read];
            read += 1;
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + directions[direction];
                int nextColumn = column + directions[direction + 1];
                if (nextRow >= 0 && nextRow < grid.length && nextColumn >= 0 && nextColumn < grid[0].length) {
                    if (grid[nextRow][nextColumn] == 1 && !visited[nextRow][nextColumn]) {
                        visited[nextRow][nextColumn] = true;
                        rows[count] = nextRow;
                        columns[count] = nextColumn;
                        count += 1;
                    }
                }
            }
        }
        return count;
    }
}
