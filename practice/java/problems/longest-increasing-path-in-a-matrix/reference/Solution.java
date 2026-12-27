class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int[][] lengths = new int[matrix.length][matrix[0].length];
        int best = 0;
        int[] directions = new int[]{1, 0, -1, 0, 1};
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[0].length; column++) {
                best = Math.max(best, visit(matrix, lengths, directions, row, column));
            }
        }
        return best;
    }

    private int visit(int[][] matrix, int[][] lengths, int[] directions, int row, int column) {
        if (lengths[row][column] > 0) {
            return lengths[row][column];
        }
        int best = 1;
        for (int direction = 0; direction < 4; direction++) {
            int r = row + directions[direction];
            int c = column + directions[direction + 1];
            if (r >= 0 && r < matrix.length && c >= 0 && c < matrix[0].length && matrix[r][c] > matrix[row][column]) {
                best = Math.max(best, 1 + visit(matrix, lengths, directions, r, c));
            }
        }
        lengths[row][column] = best;
        return best;
    }
}
