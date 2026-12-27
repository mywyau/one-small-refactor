from solution import Solution


def make_case(size):
    nums = [index * 7919 % size for index in range(size)]
    return Solution().contains_duplicate, (nums,), lambda answer: answer is False
