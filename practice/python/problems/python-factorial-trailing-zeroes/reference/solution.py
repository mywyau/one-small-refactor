class Solution:
    def trailing_zeroes(self, n: int) -> int:
        remaining = n
        zeros = 0
        while remaining >= 5:
            remaining = remaining // 5
            zeros += remaining
        return zeros
