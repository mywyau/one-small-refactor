class Solution:
    def length_of_last_word(self, s: str) -> int:
        index = len(s) - 1
        while index >= 0 and s[index] == ' ':
            index -= 1
        end = index
        while index >= 0 and (not s[index] == ' '):
            index -= 1
        return end - index
