class Solution:
    def my_sqrt(self, x: int) -> int:
        left = 1
        right = x
        while left <= right:
            middle = left + (right - left) // 2
            if middle <= x // middle:
                left = middle + 1
            else:
                right = middle - 1
        return right
