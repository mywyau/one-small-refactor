from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(2, solution.find_peak_element([1, 4, 8, 6, 3]))
        self.expect(0, solution.find_peak_element([9, 5, 1]))
        self.expect(2, solution.find_peak_element([2, 5, 10]))
        self.expect(0, solution.find_peak_element([7]))
