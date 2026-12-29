from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(5, solution.majority_element([5, 8, 5, 6, 5, 5, 9]))
        self.expect(-3, solution.majority_element([-3]))
        self.expect(2, solution.majority_element([1, 2, 2]))
        self.expect(4, solution.majority_element([4, 4, 1, 1, 4]))
