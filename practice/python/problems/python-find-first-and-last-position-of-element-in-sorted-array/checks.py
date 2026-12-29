from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([1, 3], solution.search_range([2, 4, 4, 4, 7], 4))
        self.expect([-1, -1], solution.search_range([2, 4, 7], 6))
        self.expect([-1, -1], solution.search_range([], 5))
        self.expect([1, 2], solution.search_range([0, 2147483647, 2147483647], 2147483647))
