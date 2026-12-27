class Solution {
    public void rotate(int[][] matrix) {
        int size = matrix.length;
        for (int row = 0; row < size; row++) {
            for (int column = row + 1; column < size; column++) {
                int saved = matrix[row][column];
                matrix[row][column] = matrix[column][row];
                matrix[column][row] = saved;
            }
        }
        for (int[] row : matrix) {
            for (int left = 0; left < size / 2; left++) {
                int right = size - 1 - left;
                int saved = row[left];
                row[left] = row[right];
                row[right] = saved;
            }
        }
    }
}
