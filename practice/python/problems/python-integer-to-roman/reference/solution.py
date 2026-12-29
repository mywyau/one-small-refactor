class Solution:
    def int_to_roman(self, num: int) -> str:
        values = [1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1]
        symbols = ['M', 'CM', 'D', 'CD', 'C', 'XC', 'L', 'XL', 'X', 'IX', 'V', 'IV', 'I']
        remaining = num
        result = ''
        for index in range(len(values)):
            while remaining >= values[index]:
                result = result + symbols[index]
                remaining -= values[index]
        return result
