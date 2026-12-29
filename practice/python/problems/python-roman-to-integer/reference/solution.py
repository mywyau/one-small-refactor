class Solution:
    def roman_to_int(self, s: str) -> int:
        total = 0
        nextValue = 0
        for index in range(len(s) - 1, -1, -1):
            value = self.roman_value(s[index])
            if value < nextValue:
                total -= value
            else:
                total += value
            nextValue = value
        return total

    def roman_value(self, symbol: str) -> int:
        if symbol == 'I':
            return 1
        if symbol == 'V':
            return 5
        if symbol == 'X':
            return 10
        if symbol == 'L':
            return 50
        if symbol == 'C':
            return 100
        if symbol == 'D':
            return 500
        return 1000
