from models import QuadNode


class Solution:
    def construct(self, grid: list[list[int]]) -> QuadNode:
        size = len(grid)
        sums = [[0] * (size + 1) for _ in range(size + 1)]
        for row in range(size):
            for col in range(size):
                sums[row + 1][col + 1] = grid[row][col] + sums[row][col + 1] + sums[row + 1][col] - sums[row][col]
        return self.build(sums, 0, 0, size)

    def build(self, sums: list[list[int]], row: int, col: int, size: int) -> QuadNode:
        bottom = row + size
        right = col + size
        count = sums[bottom][right] - sums[row][right] - sums[bottom][col] + sums[row][col]
        if count == 0 or count == size * size:
            return QuadNode(count > 0, True)
        half = size // 2
        topLeft = self.build(sums, row, col, half)
        topRight = self.build(sums, row, col + half, half)
        bottomLeft = self.build(sums, row + half, col, half)
        bottomRight = self.build(sums, row + half, col + half, half)
        return QuadNode(False, False, topLeft, topRight, bottomLeft, bottomRight)
