class Solution:
    def maximal_square(self, matrix: list[list[str]]) -> int:
        best = 0
        sizes = [0] * (len(matrix[0]) + 1)
        for row in matrix:
            diagonal = 0
            for col in range(1, len(sizes)):
                above = sizes[col]
                if row[col - 1] == '1':
                    sizes[col] = 1 + min(diagonal, min(above, sizes[col - 1]))
                else:
                    sizes[col] = 0
                best = max(best, sizes[col])
                diagonal = above
        return best * best
