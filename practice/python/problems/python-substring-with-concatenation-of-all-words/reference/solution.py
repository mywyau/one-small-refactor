class Solution:
    def find_substring(self, s: str, words: list[str]) -> list[int]:
        result = []
        if len(words) == 0:
            return result
        width = len(words[0])
        required = {}
        for word in words:
            required[word] = required.get(word, 0) + 1
        for offset in range(width):
            left = offset
            right = offset
            count = 0
            seen = {}
            while right + width <= len(s):
                incoming = s[right:right + width]
                right += width
                if required.get(incoming, 0) == 0:
                    left = right
                    count = 0
                    seen = {}
                else:
                    seen[incoming] = seen.get(incoming, 0) + 1
                    count += 1
                    while seen.get(incoming, 0) > required.get(incoming, 0):
                        outgoing = s[left:left + width]
                        seen[outgoing] = seen.get(outgoing, 0) - 1
                        left += width
                        count -= 1
                    if count == len(words):
                        result.append(left)
        return result
