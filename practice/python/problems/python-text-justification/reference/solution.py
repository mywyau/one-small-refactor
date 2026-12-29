class Solution:
    def full_justify(self, words: list[str], maxWidth: int) -> list[str]:
        result = []
        first = 0
        while first < len(words):
            end = first + 1
            letters = len(words[first])
            while end < len(words) and letters + len(words[end]) + end - first <= maxWidth:
                letters += len(words[end])
                end += 1
            gaps = end - first - 1
            line = []
            line.append(words[first])
            if end == len(words) or gaps == 0:
                for index in range(first + 1, end):
                    line.append(' ')
                    line.append(words[index])
                line.append(' ' * (maxWidth - letters - gaps))
            else:
                spacesNeeded = maxWidth - letters
                for index in range(gaps):
                    width = spacesNeeded // gaps
                    if index < spacesNeeded % gaps:
                        width += 1
                    line.append(' ' * width)
                    line.append(words[first + index + 1])
            result.append(''.join(line))
            first = end
        return result
