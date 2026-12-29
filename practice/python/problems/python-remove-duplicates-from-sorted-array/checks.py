from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = [-4, -4, 0, 0, 0, 6]
        length1 = solution.remove_duplicates(input1)
        self.expect(3, length1)
        self.expect([-4, 0, 6], input1[:length1])
        input2 = [2, 2]
        length2 = solution.remove_duplicates(input2)
        self.expect(1, length2)
        self.expect([2], input2[:length2])
        input3 = []
        length3 = solution.remove_duplicates(input3)
        self.expect(0, length3)
        self.expect([], input3[:length3])
        input4 = [1, 2, 3]
        length4 = solution.remove_duplicates(input4)
        self.expect(3, length4)
        self.expect([1, 2, 3], input4[:length4])
