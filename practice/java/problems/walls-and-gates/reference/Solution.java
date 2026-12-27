class Solution {
    public void wallsAndGates(int[][] rooms) {
        if (rooms.length == 0 || rooms[0].length == 0) {
            return;
        }
        int rows = rooms.length;
        int columns = rooms[0].length;
        int[] queue = new int[rows * columns];
        int read = 0;
        int next = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (rooms[row][column] == 0) {
                    queue[next] = row * columns + column;
                    next += 1;
                }
            }
        }
        int[] directions = new int[]{1, 0, -1, 0, 1};
        while (read < next) {
            int row = queue[read] / columns;
            int column = queue[read] % columns;
            read += 1;
            for (int direction = 0; direction < 4; direction++) {
                int r = row + directions[direction];
                int c = column + directions[direction + 1];
                if (r >= 0 && r < rows && c >= 0 && c < columns && rooms[r][c] == 2147483647) {
                    rooms[r][c] = rooms[row][column] + 1;
                    queue[next] = r * columns + c;
                    next += 1;
                }
            }
        }
    }
}
