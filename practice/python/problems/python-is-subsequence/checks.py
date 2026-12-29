from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.is_subsequence("acd", "abcde"))
        self.expect(False, solution.is_subsequence("aec", "abcde"))
        self.expect(True, solution.is_subsequence("", "sample"))
        self.expect(False, solution.is_subsequence("aaa", "aa"))
