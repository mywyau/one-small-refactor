class Solution:
    def str_str(self, haystack: str, needle: str) -> int:
        if len(needle) == 0:
            return 0
        fallback = [0] * len(needle)
        matched = 0
        for index in range(1, len(needle)):
            while matched > 0 and needle[index] != needle[matched]:
                matched = fallback[matched - 1]
            if needle[index] == needle[matched]:
                matched += 1
            fallback[index] = matched
        matched = 0
        for index in range(len(haystack)):
            while matched > 0 and haystack[index] != needle[matched]:
                matched = fallback[matched - 1]
            if haystack[index] == needle[matched]:
                matched += 1
                if matched == len(needle):
                    return index - matched + 1
        return -1
