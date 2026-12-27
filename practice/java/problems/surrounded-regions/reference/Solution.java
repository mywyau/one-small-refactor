class Solution {
    public void solve(char[][] board) {
        if (board.length == 0 || board[0].length == 0) {
            return;
        }
        int rows = board.length;
        int columns = board[0].length;
        int[] queue = new int[rows * columns];
        int read = 0;
        int next = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if ((r == 0 || r == rows - 1 || c == 0 || c == columns - 1) && board[r][c] == 'O') {
                    board[r][c] = '#';
                    queue[next] = r * columns + c;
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
                if (r >= 0 && r < rows && c >= 0 && c < columns && board[r][c] == 'O') {
                    board[r][c] = '#';
                    queue[next] = r * columns + c;
                    next += 1;
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }
}
