class Solution:
    def range_bitwise_and(self, left: int, right: int) -> int:
        low = left
        high = right
        shifted = 0
        while low != high:
            low = low >> 1
            high = high >> 1
            shifted += 1
        return low << shifted
