from solution import Solution


def make_case(size):
    # The only matching pair is at the end, after an unsorted prefix.
    nums = [*range(size - 3, -1, -1), size - 2, size - 1]
    target = nums[-2] + nums[-1]

    def correct(answer):
        if not isinstance(answer, (list, tuple)) or len(answer) != 2:
            return False
        first, second = answer
        return type(first) is int and type(second) is int and {first, second} == {size - 2, size - 1}

    return Solution().two_sum, (nums, target), correct
