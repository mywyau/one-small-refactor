class Solution {
    public QuadNode construct(int[][] grid) {
        int size = grid.length;
        int[][] sums = new int[size + 1][size + 1];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                sums[row + 1][col + 1] = grid[row][col] + sums[row][col + 1] + sums[row + 1][col] - sums[row][col];
            }
        }
        return build(sums, 0, 0, size);
    }

    private QuadNode build(int[][] sums, int row, int col, int size) {
        int bottom = row + size;
        int right = col + size;
        int count = sums[bottom][right] - sums[row][right] - sums[bottom][col] + sums[row][col];
        if (count == 0 || count == size * size) {
            return new QuadNode(count > 0, true);
        }
        int half = size / 2;
        QuadNode topLeft = build(sums, row, col, half);
        QuadNode topRight = build(sums, row, col + half, half);
        QuadNode bottomLeft = build(sums, row + half, col, half);
        QuadNode bottomRight = build(sums, row + half, col + half, half);
        return new QuadNode(false, false, topLeft, topRight, bottomLeft, bottomRight);
    }
}
