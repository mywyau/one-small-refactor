from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.is_isomorphic("paper", "title"))
        self.expect(False, solution.is_isomorphic("foo", "bar"))
        self.expect(False, solution.is_isomorphic("ab", "aa"))
        self.expect(False, solution.is_isomorphic("a", "ax"))
