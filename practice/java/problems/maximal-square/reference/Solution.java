class Solution {
    public int maximalSquare(char[][] matrix) {
        int best = 0;
        int[] sizes = new int[matrix[0].length + 1];
        for (char[] row : matrix) {
            int diagonal = 0;
            for (int col = 1; col < sizes.length; col++) {
                int above = sizes[col];
                if (row[col - 1] == '1') {
                    sizes[col] = 1 + Math.min(diagonal, Math.min(above, sizes[col - 1]));
                } else {
                    sizes[col] = 0;
                }
                best = Math.max(best, sizes[col]);
                diagonal = above;
            }
        }
        return best * best;
    }
}
