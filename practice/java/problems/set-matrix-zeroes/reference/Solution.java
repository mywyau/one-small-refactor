class Solution {
    public void setZeroes(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        boolean firstColumn = false;
        boolean firstRow = false;
        for (int[] row : matrix) {
            firstColumn = firstColumn || row[0] == 0;
        }
        for (int value : matrix[0]) {
            firstRow = firstRow || value == 0;
        }
        for (int row = 1; row < matrix.length; row++) {
            for (int column = 1; column < matrix[0].length; column++) {
                if (matrix[row][column] == 0) {
                    matrix[row][0] = 0;
                    matrix[0][column] = 0;
                }
            }
        }
        for (int row = 1; row < matrix.length; row++) {
            for (int column = 1; column < matrix[0].length; column++) {
                if (matrix[row][0] == 0 || matrix[0][column] == 0) {
                    matrix[row][column] = 0;
                }
            }
        }
        if (firstColumn) {
            for (int[] row : matrix) {
                row[0] = 0;
            }
        }
        if (firstRow) {
            for (int column = 0; column < matrix[0].length; column++) {
                matrix[0][column] = 0;
            }
        }
    }
}
