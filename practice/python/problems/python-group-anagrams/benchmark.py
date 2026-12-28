from collections.abc import Collection

from solution import Solution


def make_case(size):
    words = [""] * size
    partners = {}
    for group in range(size // 2):
        letters = []
        code = group
        # Each place uses a disjoint alphabet so two groups cannot be anagrams.
        for place in range(5):
            letters.append(chr(ord("a") + 5 * place + code % 5))
            code //= 5
        first = "".join(letters)
        second = first[::-1]
        words[group] = first
        words[size - 1 - group] = second
        partners[first] = second
        partners[second] = first

    def correct(answer):
        if not isinstance(answer, Collection) or len(answer) != size // 2:
            return False
        for group in answer:
            if not isinstance(group, Collection) or len(group) != 2:
                return False
            first, second = group
            if not isinstance(first, str) or not isinstance(second, str) or partners.pop(first, None) != second:
                return False
            del partners[second]
        return True

    return Solution().group_anagrams, (words,), correct
