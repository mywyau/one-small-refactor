from check_helpers import PracticeChecks, chain, values
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([2, 4], values(solution.delete_duplicates(chain(1, 1, 2, 3, 3, 4))))
        self.expect([], values(solution.delete_duplicates(chain(2, 2, 2))))
        self.expect([1, 2, 3], values(solution.delete_duplicates(chain(1, 2, 3))))
        self.expect([1, 3], values(solution.delete_duplicates(chain(1, 2, 2, 3, 4, 4))))
