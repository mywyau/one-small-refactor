from check_helpers import PracticeChecks, chain, values
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([1, 2, 3, 5, 4, 3], values(solution.partition(chain(3, 5, 1, 4, 2, 3), 3)))
        self.expect([2, 4], values(solution.partition(chain(4, 2), 3)))
        self.expect([0], values(solution.partition(chain(0), 0)))
        self.expect([], values(solution.partition(None, 3)))
