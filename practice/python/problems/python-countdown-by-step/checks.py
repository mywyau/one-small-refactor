from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([8, 5, 2], solution.countdown(8, 3))
        self.expect([6, 3, 0], solution.countdown(6, 3))
        self.expect([0], solution.countdown(0, 4))
        self.expect([4], solution.countdown(4, 9))
        self.expect([3, 2, 1, 0], solution.countdown(3, 1))
