class Solution:
    def calculate(self, s: str) -> int:
        totals = [0] * len(s)
        signs = [0] * len(s)
        depth = 0
        total = 0
        sign = 1
        index = 0
        while index < len(s):
            token = s[index]
            if token.isdigit():
                number = 0
                while index < len(s) and s[index].isdigit():
                    number = number * 10 + ord(s[index]) - ord('0')
                    index += 1
                total += sign * number
            else:
                if token == '+':
                    sign = 1
                elif token == '-':
                    sign = -1
                elif token == '(':
                    totals[depth] = total
                    signs[depth] = sign
                    depth += 1
                    total = 0
                    sign = 1
                elif token == ')':
                    depth -= 1
                    total = totals[depth] + signs[depth] * total
                index += 1
        return total
