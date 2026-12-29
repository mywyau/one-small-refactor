from check_helpers import PracticeChecks, chain, values
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([4, 2, 8, 6, 5], values(solution.reverse_between(chain(4, 6, 8, 2, 5), 2, 4)))
        self.expect([3, 2, 1], values(solution.reverse_between(chain(1, 2, 3), 1, 3)))
        self.expect([7], values(solution.reverse_between(chain(7), 1, 1)))
        self.expect([3, 4, 5], values(solution.reverse_between(chain(3, 4, 5), 2, 2)))
