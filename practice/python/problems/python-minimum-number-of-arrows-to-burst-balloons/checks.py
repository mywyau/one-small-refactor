from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(2, solution.find_min_arrow_shots([[1, 4], [4, 7], [8, 10]]))
        self.expect(2, solution.find_min_arrow_shots([[0, 9], [2, 3], [3, 4], [7, 8]]))
        self.expect(3, solution.find_min_arrow_shots([[1, 2], [3, 4], [5, 6]]))
        self.expect(0, solution.find_min_arrow_shots([]))
