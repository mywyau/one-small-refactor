class Solution:
    def is_isomorphic(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False
        left = [0] * 128
        right = [0] * 128
        for index in range(len(s)):
            first = ord(s[index])
            second = ord(t[index])
            if left[first] != right[second]:
                return False
            left[first] = index + 1
            right[second] = index + 1
        return True
