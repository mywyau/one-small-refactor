class Solution:
    def min_path_sum(self, grid: list[list[int]]) -> int:
        costs = [0] * len(grid[0])
        costs[0] = grid[0][0]
        for col in range(1, len(costs)):
            costs[col] = costs[col - 1] + grid[0][col]
        for row in range(1, len(grid)):
            costs[0] += grid[row][0]
            for col in range(1, len(costs)):
                costs[col] = grid[row][col] + min(costs[col], costs[col - 1])
        return costs[len(costs) - 1]
