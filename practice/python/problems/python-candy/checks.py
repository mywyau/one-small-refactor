from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(7, solution.candy([1, 4, 3, 2]))
        self.expect(3, solution.candy([3, 3, 3]))
        self.expect(9, solution.candy([5, 2, 1, 4, 3]))
        self.expect(1, solution.candy([7]))
