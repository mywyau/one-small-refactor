class Solution:
    def is_subsequence(self, s: str, t: str) -> bool:
        matched = 0
        for index in range(len(t)):
            if matched < len(s) and s[matched] == t[index]:
                matched += 1
        return matched == len(s)
