class Solution:
    def is_palindrome(self, x: int) -> bool:
        if x < 0 or (x != 0 and x % 10 == 0):
            return False
        remaining = x
        reversedHalf = 0
        while remaining > reversedHalf:
            reversedHalf = reversedHalf * 10 + remaining % 10
            remaining = remaining // 10
        return remaining == reversedHalf or remaining == reversedHalf // 10
