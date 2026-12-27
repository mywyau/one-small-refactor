from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        first = [1, 3, 7, 9]
        second = [2, 3, 9, 10]
        self.expect(2, solution.count_shared_readings(first, second))
        self.expect([1, 3, 7, 9], first)
        self.expect([2, 3, 9, 10], second)
        self.expect(0, solution.count_shared_readings([], [1, 2]))
        self.expect(0, solution.count_shared_readings([1, 2], []))
        self.expect(0, solution.count_shared_readings([1, 2], [3, 4]))
        self.expect(3, solution.count_shared_readings([-5, -2, 0, 4], [-5, -3, 0, 3, 4]))
        self.expect(1, solution.count_shared_readings([7], [7]))
        self.expect(1, solution.count_shared_readings([1, 2, 3], [3]))
