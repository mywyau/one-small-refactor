class Solution {
    public void gameOfLife(int[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                int neighbours = 0;
                for (int dr = -1; dr < 2; dr++) {
                    for (int dc = -1; dc < 2; dc++) {
                        int r = row + dr;
                        int c = col + dc;
                        if ((dr != 0 || dc != 0) && r >= 0 && r < board.length && c >= 0 && c < board[r].length) {
                            neighbours += board[r][c] & 1;
                        }
                    }
                }
                if (neighbours == 3 || neighbours == 2 && board[row][col] == 1) {
                    board[row][col] |= 2;
                }
            }
        }
        for (int[] row : board) {
            for (int col = 0; col < row.length; col++) {
                row[col] >>= 1;
            }
        }
    }
}
