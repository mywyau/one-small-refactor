from check_helpers import PracticeChecks, chain, values
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([-3, -3, 0, 4, 6], values(solution.sort_list(chain(6, -3, 4, 0, -3))))
        self.expect([1, 2], values(solution.sort_list(chain(2, 1))))
        self.expect([4], values(solution.sort_list(chain(4))))
        self.expect([], values(solution.sort_list(None)))
