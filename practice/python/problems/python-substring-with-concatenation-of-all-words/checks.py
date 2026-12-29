from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.any_order([0, 9], solution.find_substring("barfoofoofoobar", ["foo", "bar"]))
        self.any_order([0, 1, 2], solution.find_substring("aaaaaa", ["aa", "aa"]))
        self.any_order([], solution.find_substring("bluegreenred", ["blue", "blue"]))
        self.any_order([0, 3], solution.find_substring("catdogcat", ["cat", "dog"]))
