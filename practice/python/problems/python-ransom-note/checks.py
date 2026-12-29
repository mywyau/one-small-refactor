from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.can_construct("aab", "baca"))
        self.expect(False, solution.can_construct("aa", "bac"))
        self.expect(True, solution.can_construct("abc", "cba"))
        self.expect(True, solution.can_construct("", "word"))
