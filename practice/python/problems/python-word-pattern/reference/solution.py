class Solution:
    def word_pattern(self, pattern: str, s: str) -> bool:
        wordsFound = s.split()
        if len(pattern) != len(wordsFound):
            return False
        letters = [0] * 26
        positions = {}
        for index in range(len(pattern)):
            letter = ord(pattern[index]) - ord('a')
            word = wordsFound[index]
            if letters[letter] != positions.get(word, 0):
                return False
            letters[letter] = index + 1
            positions[word] = index + 1
        return True
