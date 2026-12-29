class Solution:
    def unique_paths_with_obstacles(self, obstacleGrid: list[list[int]]) -> int:
        paths = [0] * len(obstacleGrid[0])
        paths[0] = 1
        for row in obstacleGrid:
            for col in range(len(row)):
                if row[col] == 1:
                    paths[col] = 0
                elif col > 0:
                    paths[col] += paths[col - 1]
        return paths[len(paths) - 1]
