class Solution:
    def reverse_words(self, s: str) -> str:
        wordsFound = s.strip().split()
        reversedWords = []
        for index in range(len(wordsFound) - 1, -1, -1):
            reversedWords.append(wordsFound[index])
        return ' '.join(reversedWords)
