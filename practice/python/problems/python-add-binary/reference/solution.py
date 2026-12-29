class Solution:
    def add_binary(self, a: str, b: str) -> str:
        result = ['\x00'] * (max(len(a), len(b)) + 1)
        write = len(result)
        i = len(a) - 1
        j = len(b) - 1
        carry = 0
        while i >= 0 or j >= 0 or carry > 0:
            total = carry
            if i >= 0:
                total += ord(a[i]) - ord('0')
                i -= 1
            if j >= 0:
                total += ord(b[j]) - ord('0')
                j -= 1
            write -= 1
            result[write] = chr(ord('0') + total % 2)
            carry = total // 2
        return ''.join(result[write:])
