from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(3, solution.min_sub_array_len(11, [1, 2, 3, 4, 5]))
        self.expect(1, solution.min_sub_array_len(5, [5, 1]))
        self.expect(0, solution.min_sub_array_len(9, [1, 1, 1]))
        self.expect(2, solution.min_sub_array_len(8, [4, 4, 3]))
