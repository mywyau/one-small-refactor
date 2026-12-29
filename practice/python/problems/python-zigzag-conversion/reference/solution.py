class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if numRows == 1 or numRows >= len(s):
            return s
        output = ['\x00'] * len(s)
        written = 0
        period = 2 * (numRows - 1)
        for row in range(numRows):
            index = row
            while index < len(s):
                output[written] = s[index]
                written += 1
                diagonal = index + period - 2 * row
                if row > 0 and row < numRows - 1 and (diagonal < len(s)):
                    output[written] = s[diagonal]
                    written += 1
                index += period
        return ''.join(output[0:])
