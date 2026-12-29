from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(2, solution.search_insert([2, 4, 7, 9], 7))
        self.expect(2, solution.search_insert([2, 4, 7, 9], 5))
        self.expect(0, solution.search_insert([2, 4, 7, 9], 1))
        self.expect(4, solution.search_insert([2, 4, 7, 9], 12))
