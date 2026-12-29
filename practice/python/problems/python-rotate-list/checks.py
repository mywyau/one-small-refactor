from check_helpers import PracticeChecks, chain, values
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([6, 7, 3, 4, 5], values(solution.rotate_right(chain(3, 4, 5, 6, 7), 2)))
        self.expect([3, 1, 2], values(solution.rotate_right(chain(1, 2, 3), 4)))
        self.expect([9], values(solution.rotate_right(chain(9), 0)))
        self.expect([], values(solution.rotate_right(None, 13)))
