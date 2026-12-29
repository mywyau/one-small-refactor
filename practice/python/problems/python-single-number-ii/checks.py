from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(-5, solution.single_number([2, 7, 7, 2, 2, 7, -5]))
        self.expect(6, solution.single_number([4, 4, 4, 6]))
        self.expect(0, solution.single_number([-1, -1, -1, 0]))
        self.expect(9, solution.single_number([9]))
