class Solution:
    def longest_common_prefix(self, strs: list[str]) -> str:
        shortest = len(strs[0])
        for word in strs:
            limit = min(shortest, len(word))
            shared = 0
            while shared < limit and strs[0][shared] == word[shared]:
                shared += 1
            shortest = shared
        return strs[0][0:shortest]
