from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(10, solution.max_subarray_sum_circular([5, -3, 5]))
        self.expect(-2, solution.max_subarray_sum_circular([-4, -2, -8]))
        self.expect(3, solution.max_subarray_sum_circular([1, -2, 3, -2]))
        self.expect(4, solution.max_subarray_sum_circular([4]))
