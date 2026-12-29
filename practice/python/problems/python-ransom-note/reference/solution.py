class Solution:
    def can_construct(self, ransomNote: str, magazine: str) -> bool:
        counts = [0] * 26
        a = ord('a')
        for index in range(len(magazine)):
            counts[ord(magazine[index]) - a] += 1
        for index in range(len(ransomNote)):
            letter = ord(ransomNote[index]) - a
            if counts[letter] == 0:
                return False
            counts[letter] -= 1
        return True
