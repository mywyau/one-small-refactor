class Solution:
    def minimum_total(self, triangle: list[list[int]]) -> int:
        rows = len(triangle)
        costs = [0] * rows
        for col in range(rows):
            costs[col] = triangle[rows - 1][col]
        for row in range(rows - 2, -1, -1):
            for col in range(row + 1):
                costs[col] = triangle[row][col] + min(costs[col], costs[col + 1])
        return costs[0]
