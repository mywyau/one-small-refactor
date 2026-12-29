from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.contains_nearby_duplicate([2, 9, 2, 3], 2))
        self.expect(False, solution.contains_nearby_duplicate([1, 2, 3, 1], 2))
        self.expect(True, solution.contains_nearby_duplicate([1, 0, 1, 1], 1))
        self.expect(False, solution.contains_nearby_duplicate([6, 6], 0))
