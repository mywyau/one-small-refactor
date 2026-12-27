class Solution {
    public boolean exist(char[][] board, String word) {
        if (word.length() == 0) {
            return true;
        }
        if (board.length == 0 || board[0].length == 0) {
            return false;
        }
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[0].length; column++) {
                if (search(board, visited, word, row, column, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean search(char[][] board, boolean[][] visited, String word, int row, int column, int index) {
        if (row < 0 || row >= board.length || column < 0 || column >= board[0].length) {
            return false;
        }
        if (visited[row][column] || board[row][column] != word.charAt(index)) {
            return false;
        }
        if (index + 1 == word.length()) {
            return true;
        }
        visited[row][column] = true;
        boolean found = search(board, visited, word, row + 1, column, index + 1) || search(board, visited, word, row - 1, column, index + 1) || search(board, visited, word, row, column + 1, index + 1) || search(board, visited, word, row, column - 1, index + 1);
        visited[row][column] = false;
        return found;
    }
}
