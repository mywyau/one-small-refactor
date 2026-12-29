from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = [4, -1, 2, 7, 9]
        solution.rotate(input1, 2)
        self.expect([7, 9, 4, -1, 2], input1)
        input2 = [8, 5, 1]
        solution.rotate(input2, 4)
        self.expect([1, 8, 5], input2)
        input3 = [3, 9]
        solution.rotate(input3, 0)
        self.expect([3, 9], input3)
        input4 = []
        solution.rotate(input4, 8)
        self.expect([], input4)
